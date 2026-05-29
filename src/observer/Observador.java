package observer;

/**
 * PADRÃO OBSERVER - Interface
 *
 * Define o contrato para qualquer "observador" que queira ser notificado
 * automaticamente quando algo importante acontecer em uma conta
 * (depósito, saque, transferência, juros, etc).
 */
public interface Observador {
    void atualizar(String titular, String mensagem);
}
