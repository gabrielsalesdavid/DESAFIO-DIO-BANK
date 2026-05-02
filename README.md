# 🏦 Desafio DIO Bank

Bem-vindo ao **Desafio DIO Bank**! Este é um projeto educacional que implementa um sistema bancário em Java, demonstrando conceitos fundamentais e avançados de Programação Orientada a Objetos (POO).

## 📋 Sobre o Projeto

O Desafio DIO Bank é um projeto desenvolvido como parte do BootCamp de Java da DIO, que explora os pilares da POO através da criação de um sistema bancário com diferentes tipos de contas.

### Objetivo
Implementar um sistema que permite:
- ✅ Criar contas bancárias (Corrente e Poupança)
- ✅ Realizar operações bancárias (saques, depósitos, transferências)
- ✅ Exibir extratos de forma diferenciada por tipo de conta
- ✅ Demonstrar herança, polimorfismo e interfaces

---

## 📁 Estrutura do Projeto

```
DESAFIO-DIO-BANK/
├── src/
│   ├── Banco.java              # Classe que representa um banco
│   ├── Cliente.java            # Classe que representa um cliente
│   ├── Conta.java              # Classe base para contas (superclasse)
│   ├── IConta.java             # Interface com contrato de operações
│   ├── Corrente.java           # Implementação de conta corrente
│   ├── Poupanca.java           # Implementação de conta poupança
│   └── Main.java               # Classe principal com exemplos de uso
├── bin/                        # Arquivos compilados (gerado automaticamente)
├── lib/                        # Dependências externas
├── Docs/
│   ├── Fundamentos.md          # Documentação de sintaxes e fundamentos Java
│   ├── Conceitos.md            # Documentação de conceitos avançados de POO
│   └── ...
└── README.md                   # Este arquivo
```

---

## 🏗️ Arquitetura e Componentes

### Classes Principais

#### **Banco**
Representa uma instituição bancária.
```java
@Getter
public class Banco {
    private String nome;
}
```

#### **Cliente**
Representa um cliente do banco.
```java
@Getter
public class Cliente {
    private String nome;
}
```

#### **IConta (Interface)**
Define o contrato para todas as implementações de conta:
```java
public interface IConta {
    void sacar(double valor);
    void depositar(double valor);
    void transferir(double valor, Conta contaDestino);
    void imprimirExtrato();
}
```

#### **Conta (Superclasse)**
Classe abstrata que implementa a interface `IConta` e define funcionalidades comuns:
- **Atributos:**
  - `agencia` - Número da agência (padrão: 0)
  - `numero` - Número sequencial da conta
  - `saldo` - Saldo atual da conta

- **Métodos:**
  - `sacar()` - Realiza saque
  - `depositar()` - Realiza depósito
  - `transferir()` - Transfere valores entre contas
  - `imprimirInfoBancarios()` - Exibe dados da conta

#### **Corrente (extends Conta)**
Implementação para conta corrente:
```java
public class Corrente extends Conta {
    @Override
    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta Corrente ===");
        imprimirInfoBancarios();
    }
}
```

#### **Poupanca (extends Conta)**
Implementação para conta poupança:
```java
public class Poupanca extends Conta {
    @Override
    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta Poupança ===");
        imprimirInfoBancarios();
    }
}
```

#### **Main**
Classe de entrada que demonstra o uso do sistema:
```java
public class Main {
    public static void main(String[] args) {
        Conta cc = new Corrente();
        Conta poupanca = new Poupanca();
        
        cc.depositar(100);
        cc.transferir(50, poupanca);
        
        System.out.println("Saldo corrente: " + cc.getSaldo());
        System.out.println("Saldo poupança: " + poupanca.getSaldo());
        
        cc.imprimirInfoBancarios();
        poupanca.imprimirInfoBancarios();
    }
}
```

---

## 🎓 Conceitos Implementados

### 1️⃣ **Herança (Inheritance)**
As classes `Corrente` e `Poupanca` herdam de `Conta`, reutilizando código:
```
Conta (Superclasse)
  ├── Corrente (Subclasse)
  └── Poupanca (Subclasse)
```

### 2️⃣ **Polimorfismo**
O método `imprimirExtrato()` tem comportamentos diferentes em cada subclasse:
```java
Conta cc = new Corrente();
Conta poupanca = new Poupanca();

cc.imprimirExtrato();        // Imprime "Extrato Conta Corrente"
poupanca.imprimirExtrato();  // Imprime "Extrato Conta Poupança"
```

### 3️⃣ **Interface**
`IConta` define um contrato que todas as contas devem implementar:
- Garantia de que todos os tipos de conta têm os mesmos métodos
- Flexibilidade para diferentes implementações

### 4️⃣ **Encapsulamento**
Atributos privados protegidos com getters gerados por Lombok:
```java
@Getter
private String nome;  // Acesso via getNome()
```

### 5️⃣ **Modificadores de Acesso**
- `public` - Acessível em qualquer lugar
- `protected` - Acessível em subclasses
- `private` - Acessível apenas dentro da classe

### 6️⃣ **Atributos Estáticos**
Contador compartilhado para gerar números sequenciais:
```java
private static int SEQUENCIAL = 0;  // Compartilhado por todas as contas
```

### 7️⃣ **Anotações**
- `@Getter` (Lombok) - Gera automaticamente getters
- `@Override` - Indica sobrescrita de método

---

## 📚 Documentação

Este projeto inclui documentação detalhada sobre Java e conceitos de POO:

### 📖 [Fundamentos.md](./Docs/Fundamentos.md)
Documentação sobre sintaxes e fundamentos Java:
- ✓ Estrutura de classes
- ✓ Atributos e tipos de dados
- ✓ Construtores
- ✓ Métodos
- ✓ Getters e Setters com Lombok
- ✓ Operadores aritméticos e lógicos
- ✓ String formatting
- ✓ Instanciação de objetos
- ✓ Constantes estáticas
- ✓ Convenções de nomenclatura
- ✓ Tipos de acesso

### 💡 [Conceitos.md](./Docs/Conceitos.md)
Documentação sobre conceitos avançados de POO:
- ✓ Programação Orientada a Objetos
- ✓ Herança (Inheritance)
- ✓ Polimorfismo (Polymorphism)
- ✓ Interfaces e contratos
- ✓ Encapsulamento
- ✓ Anotações (@Annotations)
- ✓ Atributos e métodos estáticos
- ✓ Responsabilidades de classes
- ✓ Relacionamentos entre classes
- ✓ Princípios SOLID
- ✓ Diagrama UML de classes
- ✓ Exercícios propostos

---

## 🚀 Como Usar

### Compilar o Projeto
```bash
javac -d bin src/*.java
```

### Executar
```bash
java -cp bin Main
```

### Saída Esperada
```
Saldo corrente: 50.0
Saldo poupança: 50.0
Agência: 0
Número: 0
Saldo: 50.0
Agência: 0
Número: 1
Saldo: 50.0
```

---

## 🛠️ Dependências

### Lombok
Este projeto utiliza **Lombok** para reduzir código boilerplate:
- Gera automaticamente getters, setters, construtores e equals/hashCode
- Instalação: Adicione ao projeto ou configure IDE

**Versão recomendada:** 1.18.30+

---

## 📊 Diagrama de Classes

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
        │ # agencia: int      │
        │ # numero: int       │
        │ # saldo: double     │
        ├─────────────────────┤
        │ + sacar()           │
        │ + depositar()       │
        │ + transferir()      │
        │ # imprimirInfo()    │
        └──────────┬──────────┘
                   │
          ┌────────┴────────┐
          │                 │
    ┌─────▼────────┐  ┌─────▼────────┐
    │   Corrente   │  │   Poupanca   │
    ├──────────────┤  ├──────────────┤
    │              │  │              │
    └──────────────┘  └──────────────┘
```

---

## 📝 Fluxo de Execução

```
Main.main()
    ↓
Criar Corrente → Construtor Corrente → Construtor Conta
    ↓
Criar Poupanca → Construtor Poupanca → Construtor Conta
    ↓
cc.depositar(100) → saldo = 100
    ↓
cc.transferir(50, poupanca)
    ├→ cc.sacar(50) → saldo = 50
    └→ poupanca.depositar(50) → saldo = 50
    ↓
Exibir saldos e informações
```

---

## ✨ Recursos Destacados

- 🎯 Implementação clara de herança e polimorfismo
- 🔒 Encapsulamento com getters automáticos (Lombok)
- 📖 Documentação completa com exemplos práticos
- 🧪 Código pronto para ser executado
- 📚 Material educacional estruturado
- 🏛️ Arquitetura orientada a objetos profissional

---

## 📖 Convenções Utilizadas

| Elemento | Convenção | Exemplo |
|----------|-----------|---------|
| Classes | PascalCase | `Conta`, `Corrente`, `Poupanca` |
| Métodos | camelCase | `sacar()`, `depositar()` |
| Atributos | camelCase | `agencia`, `numero`, `saldo` |
| Constantes | UPPER_CASE | `AGENCIA_PADRAO`, `SEQUENCIAL` |

---

## 🎓 Referências e Aprendizado

Este projeto aborda:
- ✓ Fundamentos de Java (sintaxe básica)
- ✓ Programação Orientada a Objetos (POO)
- ✓ Padrões de design (herança, interface)
- ✓ Boas práticas de código
- ✓ Documentação clara e organizada

**Para mais informações:**
- 📚 [Documentação Oficial Java](https://docs.oracle.com/en/java/)
- 📚 [Guia Lombok](https://projectlombok.org/)
- 📚 [Princípios SOLID](https://www.baeldung.com/solid-principles)

---

## 💻 IDE Recomendada

Este projeto foi desenvolvido em **Visual Studio Code** com as extensões:
- Extension Pack for Java (Microsoft)
- Lombok Annotations Support for VS Code
- Code Runner

---

## 📝 Licença

Este projeto foi desenvolvido como parte do BootCamp de Java da DIO.

---

## 👨‍💻 Autor

Desenvolvido como desafio educacional no BootCamp Java - DIO.

---

## 🤝 Contribuições

Sugestões de melhorias:
1. Adicionar validações nos métodos `sacar()` e `depositar()`
2. Criar classe abstrata `Conta` com método `imprimirExtrato()` abstrato
3. Implementar classe `Investimento` estendendo `Conta`
4. Adicionar relacionamento entre `Cliente` e `Conta`
5. Criar exceções customizadas para operações inválidas

---

**Última atualização:** 2 de maio de 2026
