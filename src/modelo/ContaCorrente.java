package modelo;

import strategy.CalculoJurosStrategy;

/**
 * Conta Corrente - usada para movimentações do dia a dia.
 * Tipo concreto criado pela ContaFactory (PADRÃO FACTORY METHOD).
 */
public class ContaCorrente extends Conta {

    public ContaCorrente(String numero, String titular, CalculoJurosStrategy estrategiaJuros) {
        super(numero, titular, estrategiaJuros);
    }

    @Override
    public String getTipo() {
        return "Corrente";
    }
}
