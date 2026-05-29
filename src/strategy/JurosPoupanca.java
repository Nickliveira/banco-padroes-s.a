package strategy;

/**
 * PADRÃO STRATEGY - Implementação Concreta
 *
 * Algoritmo de juros para Conta Poupança: rendimento mensal de 0,5%.
 */
public class JurosPoupanca implements CalculoJurosStrategy {

    private static final double TAXA = 0.005; // 0,5%

    @Override
    public double calcular(double saldo) {
        return saldo * TAXA;
    }

    @Override
    public String getDescricao() {
        return "Juros Poupança (0,5%)";
    }
}
