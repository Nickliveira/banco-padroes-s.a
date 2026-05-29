package modelo;

import strategy.CalculoJurosStrategy;

/**
 * Conta Salário - usada para receber salário, com regras restritas.
 * Tipo concreto criado pela ContaFactory (PADRÃO FACTORY METHOD).
 */
public class ContaSalario extends Conta {

    public ContaSalario(String numero, String titular, CalculoJurosStrategy estrategiaJuros) {
        super(numero, titular, estrategiaJuros);
    }

    @Override
    public String getTipo() {
        return "Salario";
    }
}
