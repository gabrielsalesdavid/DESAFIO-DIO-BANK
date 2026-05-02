# Conceitos Avançados de Java - Desafio DIO Bank

Este documento explora os conceitos orientados a objetos implementados no projeto Desafio DIO Bank.

---

## 1. Programação Orientada a Objetos (POO)

A POO organiza o código em **objetos** que representam entidades do mundo real.

### Exemplo no Projeto:
```java
Conta cc = new Corrente();  // Objeto do tipo Corrente
Conta poupanca = new Poupanca();  // Objeto do tipo Poupanca
```

Cada objeto tem:
- **Atributos** (dados): agencia, numero, saldo
- **Métodos** (comportamento): sacar(), depositar(), transferir()

---

## 2. Herança (Inheritance)

A herança permite que uma classe **reutilize** código de outra classe.

### Estrutura:
```java
public class Conta {
    protected int agencia;
    protected int numero;
    protected double saldo;
    
    public void sacar(double valor) { }
    public void depositar(double valor) { }
}

public class Corrente extends Conta {
    // Herda todos os atributos e métodos de Conta
    
    @Override
    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta Corrente ===");
        imprimirInfoBancarios();
    }
}
```

### Componentes:
- `extends` - Palavra-chave para herança
- `Corrente` - Classe filha (subclasse)
- `Conta` - Classe pai (superclasse)
- `protected` - Modificador que permite acesso em subclasses

### Vantagens:
✓ Reutilização de código  
✓ Organização hierárquica  
✓ Manutenção facilitada  
✓ Polimorfismo  

### Hierarquia do Projeto:
```
        Conta (Superclasse)
           /      \
      Corrente   Poupanca
     (Subclasse) (Subclasse)
```

---

## 3. Polimorfismo

Polimorfismo significa "muitas formas". Uma mesma operação pode ter comportamentos diferentes.

### Polimorfismo de Sobrescrita (Override)

```java
// Classe Pai
public class Conta implements IConta {
    @Override
    public void imprimirExtrato() { }
}

// Classe Filha
public class Corrente extends Conta {
    @Override
    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta Corrente ===");
    }
}

public class Poupanca extends Conta {
    @Override
    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta Poupança ===");
    }
}
```

### Comportamento Polimórfico:
```java
Conta cc = new Corrente();
Conta poupanca = new Poupanca();

cc.imprimirExtrato();        // Imprime "Conta Corrente"
poupanca.imprimirExtrato();  // Imprime "Conta Poupança"
```

**Mesma chamada, resultados diferentes!**

### Polimorfismo de Interface

```java
Conta cc = new Corrente();      // Referência Conta aponta para Corrente
cc.sacar(50);                   // Usa implementação de Conta
cc.imprimirExtrato();           // Usa implementação de Corrente
```

---

## 4. Interface (Contrato)

Uma interface define um **contrato** - um conjunto de métodos que devem ser implementados.

### Definição:
```java
public interface IConta {
    void sacar(double valor);
    void depositar(double valor);
    void transferir(double valor, Conta contaDestino);
    void imprimirExtrato();
}
```

### Implementação:
```java
public class Conta implements IConta {
    @Override
    public void sacar(double valor) {
        this.saldo -= valor;
    }
    
    @Override
    public void depositar(double valor) {
        this.saldo += valor;
    }
    
    @Override
    public void transferir(double valor, Conta contaDestino) {
        this.sacar(valor);
        contaDestino.depositar(valor);
    }
    
    @Override
    public void imprimirExtrato() {
        // Implementação da interface
    }
}
```

### Componentes:
- `interface` - Define o contrato
- `implements` - Palavra-chave para implementar interface
- `@Override` - Anotação indicando sobrescrita obrigatória

### Benefícios:
✓ Define contrato a ser seguido  
✓ Permite múltiplas implementações  
✓ Garante consistência  
✓ Facilita testes  

---

## 5. Encapsulamento

Encapsulamento protege os dados internos da classe restringindo o acesso direto.

### Exemplo:
```java
public class Banco {
    private String nome;  // Privado - não acessível diretamente
}

// Acesso direto ERRADO:
banco.nome = "Banco do Brasil";  // ❌ Erro de compilação

// Acesso correto (via getter gerado):
@Getter
public class Banco {
    private String nome;
}

String nome = banco.getNome();  // ✓ Correto
```

### Vantagens:
✓ Proteção de dados  
✓ Validação de entrada  
✓ Liberdade de mudança interna  
✓ Controle de acesso  

---

## 6. Anotações (@Annotations)

Anotações fornecem **metadados** sobre o código, não afetando execução direta.

### @Getter (Lombok)
```java
@Getter
public class Banco {
    private String nome;
}

// Lombok gera automaticamente:
public String getNome() {
    return this.nome;
}
```

### @Override
```java
@Override
public void imprimirExtrato() {
    System.out.println("=== Extrato Conta Corrente ===");
}
```

**Indica que este método sobrescreve um método da superclasse ou interface.**

---

## 7. Atributos e Métodos Estáticos

Estáticos pertencem à **classe**, não a instâncias individuais.

### Contador com Static:
```java
public class Conta {
    private static int SEQUENCIAL = 0;  // Compartilhado por todas as contas
    private int numero;
    
    public Conta() {
        this.numero = SEQUENCIAL++;  // Incrementa para cada nova conta
    }
}

Conta cc = new Corrente();       // numero = 0, SEQUENCIAL = 1
Conta poupanca = new Poupanca(); // numero = 1, SEQUENCIAL = 2
```

### Acesso Estático:
```java
int valor = Conta.AGENCIA_PADRAO;  // Acesso via classe
```

---

## 8. Métodos e Responsabilidades

Cada classe tem responsabilidades bem definidas:

### Classe Conta
- **Responsabilidade:** Gerenciar operações bancárias básicas
- **Métodos:**
  - `sacar()` - Reduz saldo
  - `depositar()` - Aumenta saldo
  - `transferir()` - Move dinheiro entre contas
  - `imprimirInfoBancarios()` - Exibe dados

### Classe Corrente
- **Responsabilidade:** Operações específicas de conta corrente
- **Método Sobrescrito:**
  - `imprimirExtrato()` - Formato específico para corrente

### Classe Poupanca
- **Responsabilidade:** Operações específicas de conta poupança
- **Método Sobrescrito:**
  - `imprimirExtrato()` - Formato específico para poupança

---

## 9. Relacionamentos entre Classes

### Composição (Tem-um)
A classe Conta não utiliza composição diretamente, mas poderia:

```java
public class Conta {
    private Cliente cliente;  // Conta TEM UM Cliente
    private Banco banco;      // Conta TEM UM Banco
}
```

### Herança (É-um)
```java
public class Corrente extends Conta {
    // Corrente É-UM tipo de Conta
}
```

### Associação
```java
public void transferir(double valor, Conta contaDestino) {
    // Conta está ASSOCIADA a outra Conta
}
```

---

## 10. Fluxo de Execução

```java
public class Main {
    public static void main(String[] args) {
        // 1. Criar objetos (instanciar)
        Conta cc = new Corrente();      // Chama construtor de Corrente
        Conta poupanca = new Poupanca(); // Chama construtor de Poupanca
        
        // 2. Fazer operações
        cc.depositar(100);              // Depósito em corrente
        cc.transferir(50, poupanca);    // Transferência
        
        // 3. Exibir resultados
        System.out.println(cc.getSaldo());        // Polimorfismo: getter
        poupanca.imprimirExtrato();               // Polimorfismo: extrato
    }
}
```

---

## 11. Princípios SOLID Aplicados

### Single Responsibility Principle (SRP)
- `Conta` - Gerencia operações bancárias
- `Corrente` - Formata extrato para corrente
- `Poupanca` - Formata extrato para poupança

### Open/Closed Principle (OCP)
- Aberto para extensão (nova classe `Investimento` pode estender `Conta`)
- Fechado para modificação (não precisa alterar `Conta`)

### Interface Segregation Principle (ISP)
- `IConta` define apenas métodos essenciais
- Implementações podem adicionar métodos específicos

---

## 12. Diagrama de Classes

```
┌─────────────────────────────────────┐
│           <<interface>>              │
│            IConta                    │
├─────────────────────────────────────┤
│ + sacar(valor): void                │
│ + depositar(valor): void            │
│ + transferir(valor, Conta): void    │
│ + imprimirExtrato(): void           │
└──────────────────┬──────────────────┘
                   │
                   │ implements
                   │
        ┌──────────▼──────────┐
        │      Conta          │
        ├─────────────────────┤
        │ - agencia: int      │
        │ - numero: int       │
        │ - saldo: double     │
        ├─────────────────────┤
        │ + sacar()           │
        │ + depositar()       │
        │ + transferir()      │
        └──────────┬──────────┘
                   │
          ┌────────┴────────┐
          │ extends         │ extends
          │                 │
    ┌─────▼────┐      ┌─────▼────┐
    │ Corrente  │      │ Poupanca │
    └───────────┘      └──────────┘
```

---

## 13. Conceitos Relacionados Não Implementados

### Abstração
Poderia tornar `Conta` abstrata:
```java
public abstract class Conta {
    public abstract void imprimirExtrato();
}
```

### Modificador Protected
```java
protected void imprimirInfoBancarios() {
    // Acessível em subclasses
}
```

---

## Resumo dos Conceitos

| Conceito | Descrição | Uso no Projeto |
|----------|-----------|----------------|
| **POO** | Organização em objetos | Estrutura de classes |
| **Herança** | Reutilização de código | Corrente/Poupanca estendem Conta |
| **Polimorfismo** | Muitas formas | imprimirExtrato() diferente |
| **Interface** | Contrato de métodos | IConta define operações |
| **Encapsulamento** | Proteção de dados | private + getters |
| **Anotações** | Metadados | @Getter, @Override |
| **Static** | Dados compartilhados | SEQUENCIAL conta contas |

---

## Exercícios Propostos

1. **Adicione método `sacar()` que verifica se há saldo suficiente**
   ```java
   public boolean sacar(double valor) {
       if (this.saldo >= valor) {
           this.saldo -= valor;
           return true;
       }
       return false;
   }
   ```

2. **Crie a classe `Investimento` estendendo `Conta`**
   - Adicione método `renderJuros(double taxa)`

3. **Implemente a classe `Cliente` com relacionamento a `Conta`**
   ```java
   public class Cliente {
       private String nome;
       private List<Conta> contas;
   }
   ```

4. **Adicione suporte a múltiplos titulares na interface**

---

**Referências:**
- [Documentação Java - Inheritance](https://docs.oracle.com/javase/tutorial/java/IandI/index.html)
- [Padrões de Design - Gang of Four](https://en.wikipedia.org/wiki/Design_Patterns)
- [SOLID Principles](https://www.baeldung.com/solid-principles)
