package modelo;

import strategy.CalculoJurosStrategy;

/**
 * Conta Poupança - voltada para guardar dinheiro e render juros mensalmente.
 * Tipo concreto criado pela ContaFactory (PADRÃO FACTORY METHOD).
 */
public class ContaPoupanca extends Conta {

    public ContaPoupanca(String numero, String titular, CalculoJurosStrategy estrategiaJuros) {
        super(numero, titular, estrategiaJuros);
    }

    @Override
    public String getTipo() {
        return "Poupanca";
    }
}
