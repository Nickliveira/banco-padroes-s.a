import singleton.BancoCentral;
import factory.ContaFactory;
import factory.ContaFactory.TipoConta;
import modelo.Conta;
import observer.NotificadorSMS;
import strategy.JurosInvestimento;

/**
 * Demonstração dos 4 padrões de projeto:
 *   1) SINGLETON      -> BancoCentral
 *   2) FACTORY METHOD -> ContaFactory cria as contas
 *   3) OBSERVER       -> Notificadores avisam o cliente
 *   4) STRATEGY       -> Cálculo de juros trocável em runtime
 */
public class Main {

    public static void main(String[] args) {

        titulo("SISTEMA BANCÁRIO - DEMONSTRAÇÃO DOS PADRÕES");

        // ---------- 1) SINGLETON ----------
        titulo("1) SINGLETON");
        BancoCentral banco = BancoCentral.getInstancia();
        BancoCentral banco2 = BancoCentral.getInstancia();
        System.out.println("Banco: " + banco.getNomeBanco());
        System.out.println("Mesma instância? " + (banco == banco2));

        // ---------- 2) FACTORY METHOD ----------
        titulo("2) FACTORY METHOD");
        Conta ana   = ContaFactory.criarConta(TipoConta.CORRENTE, "001", "Ana");
        Conta bruno = ContaFactory.criarConta(TipoConta.POUPANCA, "002", "Bruno");
        Conta carla = ContaFactory.criarConta(TipoConta.SALARIO,  "003", "Carla");

        banco.registrarConta(ana);
        banco.registrarConta(bruno);
        banco.registrarConta(carla);

        // ---------- 3) OBSERVER ----------
        titulo("3) OBSERVER");
        // Ana tem 2 SMS (titular + contato extra) - mostra que o Subject avisa N observers
        ana.adicionarObservador(new NotificadorSMS("(11) 99999-1234"));
        ana.adicionarObservador(new NotificadorSMS("(11) 98888-0000"));
        bruno.adicionarObservador(new NotificadorSMS("(11) 97777-2222"));
        carla.adicionarObservador(new NotificadorSMS("(21) 98888-5678"));
        System.out.println("Notificadores SMS cadastrados.");

        System.out.println("\n> Ana deposita R$ 1500");
        ana.depositar(1500.00);

        System.out.println("\n> Bruno deposita R$ 5000");
        bruno.depositar(5000.00);

        System.out.println("\n> Carla recebe salário R$ 2300");
        carla.depositar(2300.00);

        System.out.println("\n> Ana saca R$ 200");
        ana.sacar(200.00);

        System.out.println("\n> Ana transfere R$ 300 para Bruno");
        ana.transferir(bruno, 300.00);

        System.out.println("\n> Ana tenta sacar R$ 9999 (saldo insuficiente)");
        ana.sacar(9999.00);

        // ---------- 4) STRATEGY ----------
        titulo("4) STRATEGY");
        System.out.println("Aplicando juros (só Poupança/Investimento rendem):\n");
        ana.aplicarJuros();    // Corrente -> não rende
        bruno.aplicarJuros();  // Poupança -> 0,5%
        carla.aplicarJuros();  // Salário  -> não rende

        System.out.println("\n> Bruno troca Poupança por INVESTIMENTO (Strategy em runtime):");
        bruno.setEstrategiaJuros(new JurosInvestimento());
        bruno.aplicarJuros();

        // ---------- Estado final ----------
        titulo("SALDOS FINAIS");
        for (Conta c : banco.listarContas()) {
            System.out.println(c);
        }
    }

    private static void titulo(String t) {
        System.out.println("\n--- " + t + " ---");
    }
}
