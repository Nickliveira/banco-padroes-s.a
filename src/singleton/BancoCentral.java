package singleton;

import modelo.Conta;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * PADRÃO SINGLETON
 *
 * Garante que existirá APENAS UMA instância do BancoCentral em toda a aplicação,
 * fornecendo um ponto global de acesso a ela.
 *
 * Por que aqui faz sentido?
 *   - Em um sistema bancário não queremos duas instâncias diferentes guardando
 *     as contas dos clientes (isso causaria inconsistência de dados).
 *   - Funciona como um "repositório central" único de contas — análogo a uma
 *     conexão única com o banco de dados.
 *
 * Características desta implementação:
 *   1) Construtor PRIVADO -> ninguém de fora pode dar 'new BancoCentral()'
 *   2) Atributo estático 'instancia' -> guarda a única instância
 *   3) Método estático getInstancia() -> ponto global de acesso
 *   4) 'synchronized' para ser thread-safe (boas práticas)
 */
public class BancoCentral {

    private static BancoCentral instancia;        // (2) única instância

    private final Map<String, Conta> contas;
    private final String nomeBanco;

    private BancoCentral() {                       // (1) construtor privado
        this.contas = new HashMap<>();
        this.nomeBanco = "Banco Padrões S.A.";
    }

    public static synchronized BancoCentral getInstancia() {   // (3) ponto global
        if (instancia == null) {
            instancia = new BancoCentral();
        }
        return instancia;
    }

    // --------- Operações sobre o repositório de contas ---------

    public void registrarConta(Conta conta) {
        contas.put(conta.getNumero(), conta);
        System.out.println("criada: " + conta);
    }

    public Conta buscarConta(String numero) {
        return contas.get(numero);
    }

    public Collection<Conta> listarContas() {
        return contas.values();
    }

    public String getNomeBanco() {
        return nomeBanco;
    }
}
