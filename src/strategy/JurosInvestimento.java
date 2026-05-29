package strategy;

/**
 * PADRÃO STRATEGY - Implementação Concreta
 *
 * Algoritmo de juros para conta de Investimento: rendimento mais alto (1,2%).
 * Usado para demonstrar a TROCA DE STRATEGY em tempo de execução.
 */
public class JurosInvestimento implements CalculoJurosStrategy {

    private static final double TAXA = 0.012; // 1,2%

    @Override
    public double calcular(double saldo) {
        return saldo * TAXA;
    }

    @Override
    public String getDescricao() {
        return "Juros Investimento (1,2%)";
    }
}
