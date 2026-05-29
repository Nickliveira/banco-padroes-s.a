package factory;

import modelo.Conta;
import modelo.ContaCorrente;
import modelo.ContaPoupanca;
import modelo.ContaSalario;
import strategy.JurosPoupanca;

/**
 * PADRÃO FACTORY METHOD
 *
 * Encapsula a criação dos diferentes tipos de conta. O cliente NÃO precisa
 * saber qual classe concreta instanciar nem qual estratégia de juros injetar.
 *
 * Regra de negócio: apenas a POUPANÇA rende juros. Corrente e Salário NÃO
 * rendem, então recebem estratégia nula.
 */
public class ContaFactory {

    public enum TipoConta {
        CORRENTE, POUPANCA, SALARIO
    }

    public static Conta criarConta(TipoConta tipo, String numero, String titular) {
        switch (tipo) {
            case CORRENTE:
                return new ContaCorrente(numero, titular, null);

            case POUPANCA:
                return new ContaPoupanca(numero, titular, new JurosPoupanca());

            case SALARIO:
                return new ContaSalario(numero, titular, null);

            default:
                throw new IllegalArgumentException("Tipo de conta desconhecido: " + tipo);
        }
    }
}
