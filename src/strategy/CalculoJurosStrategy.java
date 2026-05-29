package strategy;

/**
 * PADRÃO STRATEGY - Interface
 *
 * Define o contrato comum para diferentes algoritmos de cálculo de juros.
 * Permite que a Conta troque o algoritmo em tempo de execução, sem precisar
 * usar uma cascata de if/else para decidir qual cálculo aplicar.
 */
public interface CalculoJurosStrategy {
    double calcular(double saldo);
    String getDescricao();
}
