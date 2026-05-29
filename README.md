# Banco Padrões S.A — Padrões de Projeto em Java
Aplicação Java didática que simula um **sistema de gerenciamento de contas bancárias** aplicando **quatro padrões de projeto** clássicos do GoF de forma contextualizada:
1. **Singleton**
2. **Factory Method**
3. **Strategy**
4. **Observer**

---

## 1. Estrutura do projeto

A organização é **por padrão de projeto**, justamente para deixar visualmente claro:

```
SistemaBancario/
├── README.md
└── src/
    ├── Main.java <- Demonstração de todos os padrões
    │
    ├── singleton/
    │   └── BancoCentral.java <- SINGLETON
    │
    ├── factory/
    │   └── ContaFactory.java <- FACTORY METHOD
    │
    ├── modelo/
    │   ├── Conta.java <- Classe base (Subject do Observer + Context da Strategy)
    │   │                              
    │   ├── ContaCorrente.java
    │   ├── ContaPoupanca.java
    │   └── ContaSalario.java
    │
    ├── strategy/
    │   ├── CalculoJurosStrategy.java <- STRATEGY (interface)
    │   ├── JurosCorrente.java
    │   ├── JurosPoupanca.java
    │   └── JurosInvestimento.java
    │
    └── observer/
        ├── Observador.java <- OBSERVER (interface)
        ├── NotificadorEmail.java
        ├── NotificadorSMS.java
        └── NotificadorPush.java
```

---

## 2. Padrões aplicados

### 2.1 Singleton — `singleton/BancoCentral.java`
Garante que uma classe tenha apenas uma instância e fornece um ponto global de acesso a ela.

A classe `BancoCentral` é o "repositório central" das contas. Não faz sentido existirem duas instâncias diferentes guardando contas de clientes, pois isso causaria inconsistência de dados.

Como foi implementado:
- Construtor `private` (ninguém de fora consegue dar `new BancoCentral()`).
- Atributo estático `private static BancoCentral instancia`.
- Método `public static synchronized BancoCentral getInstancia()` que cria a instância na primeira chamada (lazy initialization) e devolve a mesma referência sempre.

Em `Main.java`, chamamos `getInstancia()` duas vezes e comparamos com `==`. O resultado é `true` — é exatamente a mesma instância na memória.

É o equivalente a uma "conexão única com o banco de dados". Embora aqui ele guarde as contas em um `HashMap` em memória.

---

### 2.2 Factory Method — `factory/ContaFactory.java`
Encapsula a lógica de criação de objetos, permitindo criar diferentes subtipos sem expor as classes concretas para o cliente.

A `ContaFactory` cria os três tipos de conta (`Corrente`, `Poupanca`, `Salario`) e — detalhe importante — já injeta a **Strategy de juros adequada** para cada tipo.

```java
Conta c1 = ContaFactory.criarConta(TipoConta.CORRENTE, "001", "Ana Silva");
Conta c2 = ContaFactory.criarConta(TipoConta.POUPANCA, "002", "Bruno Costa");
```

Por que isso é melhor que dar `new` direto?
- O cliente não precisa saber qual classe concreta instanciar.
- O cliente não precisa saber qual Strategy de juros casa com qual tipo de conta.
- Para adicionar um novo tipo de conta (ex.: Conta Universitária), basta criar a classe e adicionar um `case` na factory. **Nenhum código cliente muda.**

Aqui o Factory Method já entrega a conta com a Strategy correta acoplada, mostrando como dois padrões se complementam.

---

### 2.3 Strategy — `strategy/*`
Encapsula uma família de algoritmos em classes separadas, deixando-os intercambiáveis em tempo de execução.

O cálculo de juros varia conforme o tipo de conta:
- `JurosPoupanca` -> 0,5%
- `JurosInvestimento` -> 1,2%

Todas implementam a interface `CalculoJurosStrategy`. A classe `Conta` não sabe como os juros são calculados, ela apenas delega:

```java
public void aplicarJuros() {
    double rendimento = estrategiaJuros.calcular(saldo);
    saldo += rendimento;
    // ...
}
```

Por que isso é melhor que um `if/else`? Imagine se fizéssemos:

```java
if (tipo.equals("corrente"))      rendimento = saldo * 0.001;
else if (tipo.equals("poupanca")) rendimento = saldo * 0.005;
else if (tipo.equals("invest"))   rendimento = saldo * 0.012;
```

Toda vez que aparecer um novo tipo de juros, esse `if` cresce e violamos o Princípio Aberto/Fechado (OCP). Com Strategy, basta criar uma nova classe que implementa a interface, nenhum código existente precisa ser alterado.

No `Main`, depois de aplicar os juros normais, o Bruno "migra a poupança para investimento". Em vez de criar uma conta nova, simplesmente trocamos a Strategy:

```java
contaBruno.setEstrategiaJuros(new JurosInvestimento());
contaBruno.aplicarJuros();
```

Isso é impossível de fazer elegantemente sem o Strategy.

---

### 2.4 Observer — `observer/*` + métodos em `Conta`
Define uma dependência um-para-muitos entre objetos: quando um objeto (Subject) muda de estado, todos os seus dependentes (Observers) são notificados automaticamente.

- Subject: a classe `Conta` mantém uma `List<Observador>` e expõe `adicionarObservador()` / `removerObservador()`.
- Observers: três notificadores diferentes implementam a interface `Observador`:
  - `NotificadorEmail`
  - `NotificadorSMS`
  - `NotificadorPush`

A cada operação (`depositar`, `sacar`, `transferir`, `aplicarJuros`), a conta chama `notificar(mensagem)`, que percorre os observadores e dispara o `atualizar()` em cada um.

A `Conta` não conhece os tipos concretos de notificador. Ela só fala com a interface `Observador`. Amanhã, se o banco quiser adicionar notificação por WhatsApp, basta criar `NotificadorWhatsApp implements Observador`, nenhuma linha da classe Conta precisa muda (Princípio Aberto/Fechado novamente).

Cada conta tem observadores diferentes. Ao executar, você verá que:
- Operações na conta da Ana, Bruno e Carla disparam SMS

Tudo isso em que a classe `Conta` saiba quem está ouvindo.

---

## 3. Como os padrões se conectam

O diferencial deste projeto é que os padrões não estão isolados, todos eles colaboram:

```
              Main pede uma conta
                     |
                     v
        +---------------------------+
        |   ContaFactory (FACTORY)  |
        +---------------------------+
                     |
                     | cria a conta correta E injeta...
                     v
        +-------------------------------+
        |   Conta (CONTEXT/SUBJECT)     |
        |                               |
        |  + Strategy de juros (STRAT.) |
        |  + Lista de Observadores (OBS)|
        +-------------------------------+
                     |
                     | é registrada em...
                     v
        +---------------------------+
        |  BancoCentral (SINGLETON) |
        +---------------------------+
```

- Factory cria a Conta já com a Strategy apropriada.
- Conta é o Context da Strategy e o Subject do Observer.
- Cada Conta é armazenada no Singleton central.

---

**Autores:** Nicolas Oliveira (838094) e Enzo Botoloto (838500)
**Disciplina:** Padrões e Projetos de Software