package observer;

/**
 * PADRÃO OBSERVER - Observador Concreto
 *
 * Simula o envio de notificações por SMS quando há movimentação na conta.
 */
public class NotificadorSMS implements Observador {

    private String telefone;

    public NotificadorSMS(String telefone) {
        this.telefone = telefone;
    }

    @Override
    public void atualizar(String titular, String mensagem) {
        System.out.println("  [SMS " + telefone + "] " + titular + " - " + mensagem);
    }
}
