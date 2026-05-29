package modelo;

import strategy.CalculoJurosStrategy;
import observer.Observador;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe abstrata que representa uma Conta Bancária genérica.
 *
 * Esta classe é o "Subject" do padrão OBSERVER (mantém lista de observadores
 * e os notifica) e o "Context" do padrão STRATEGY (delega o cálculo de juros
 * para uma estratégia injetada).
 */
public abstract class Conta {

    protected String numero;
    protected String titular;
    protected double saldo;
    protected CalculoJurosStrategy estrategiaJuros;       // STRATEGY
    private List<Observador> observadores = new ArrayList<>(); // OBSERVER

    public Conta(String numero, String titular, CalculoJurosStrategy estrategiaJuros) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = 0.0;
        this.estrategiaJuros = estrategiaJuros;
    }

    // --------- Operações bancárias (disparam o OBSERVER) ---------

    public void depositar(double valor) {
        if (valor <= 0) return;
        saldo += valor;
        notificar(String.format("depósito R$ %.2f (saldo R$ %.2f)", valor, saldo));
    }

    public boolean sacar(double valor) {
        if (valor <= 0) return false;
        if (saldo < valor) {
            notificar(String.format("saque R$ %.2f NEGADO (saldo insuficiente)", valor));
            return false;
        }
        saldo -= valor;
        notificar(String.format("saque R$ %.2f (saldo R$ %.2f)", valor, saldo));
        return true;
    }

    public boolean transferir(Conta destino, double valor) {
        if (this.saldo < valor) {
            notificar(String.format("transferência R$ %.2f NEGADA", valor));
            return false;
        }
        this.saldo -= valor;
        destino.saldo += valor;
        notificar(String.format("enviou R$ %.2f para %s", valor, destino.getTitular()));
        destino.notificar(String.format("recebeu R$ %.2f de %s", valor, this.titular));
        return true;
    }

    /** Delegação ao STRATEGY: a Conta não sabe COMO calcular os juros. */
    public void aplicarJuros() {
        if (estrategiaJuros == null) {
            System.out.printf("- %-7s (%s): NÃO rende juros%n", titular, getTipo());
            return;
        }
        double rendimento = estrategiaJuros.calcular(saldo);
        saldo += rendimento;
        System.out.printf("- %-7s (%s): rendimento R$ %.2f -> saldo R$ %.2f%n",
                titular, estrategiaJuros.getDescricao(), rendimento, saldo);
    }

    // --------- STRATEGY: permite trocar o algoritmo em runtime ---------

    public void setEstrategiaJuros(CalculoJurosStrategy estrategiaJuros) {
        this.estrategiaJuros = estrategiaJuros;
    }

    // --------- OBSERVER: gerenciamento de observadores ---------

    public void adicionarObservador(Observador o) {
        observadores.add(o);
    }

    public void removerObservador(Observador o) {
        observadores.remove(o);
    }

    protected void notificar(String mensagem) {
        for (Observador o : observadores) {
            o.atualizar(titular, mensagem);
        }
    }

    // --------- Getters ---------

    public String getNumero()  { return numero; }
    public String getTitular() { return titular; }
    public double getSaldo()   { return saldo; }

    public abstract String getTipo();

    @Override
    public String toString() {
        return String.format("%-8s nº %s - %-6s saldo R$ %.2f",
                getTipo(), numero, titular, saldo);
    }
}
