# Fundamentos de Java - Desafio DIO Bank

Este documento apresenta os fundamentos de sintaxe Java utilizados no projeto Desafio DIO Bank.

## 1. Estrutura de uma Classe

```java
public class Banco {
    private String nome;
}
```

**Componentes:**
- `public` - Modificador de acesso (visível em todo o projeto)
- `class` - Palavra-chave para definir uma classe
- `Banco` - Nome da classe (PascalCase)
- `private` - Atributo acessível apenas dentro da classe

---

## 2. Atributos (Variáveis de Instância)

```java
private String nome;
private static int SEQUENCIAL = 0;
protected int agencia;
protected double saldo;
```

**Tipos de Modificadores:**
- `private` - Apenas a classe pode acessar
- `protected` - A classe e suas subclasses podem acessar
- `static` - Compartilhado por todas as instâncias (pertence à classe, não ao objeto)

**Tipos de Dados Primitivos:**
- `String` - Texto
- `int` - Números inteiros
- `double` - Números com casas decimais

---

## 3. Método Construtor

```java
public Conta() {
    this.agencia = Conta.AGENCIA_PADRAO;
    this.numero = SEQUENCIAL++;
}
```

**Características:**
- Mesmo nome da classe
- Executado automaticamente ao criar um objeto
- `this` - Referência ao objeto atual
- `Conta.AGENCIA_PADRAO` - Acesso a atributo estático da classe

---

## 4. Métodos

```java
public void sacar(double valor) {
    this.saldo -= valor;
}
```

**Componentes:**
- `public` - Pode ser chamado de qualquer lugar
- `void` - Não retorna valor
- `valor` - Parâmetro do método
- `double` - Tipo do parâmetro
- `-=` - Operador de atribuição composta (subtração)

---

## 5. Getters e Setters com Lombok

```java
@Getter
public class Banco {
    private String nome;
}
```

**@Getter (Anotação):**
- Gera automaticamente métodos getters
- Elimina código repetitivo
- `Lombok` é uma biblioteca que processa anotações

**Uso:**
```java
banco.getNome(); // Getter gerado automaticamente
```

---

## 6. Operadores

### Operadores Aritméticos
```java
this.saldo -= valor;  // Subtração: saldo = saldo - valor
this.saldo += valor;  // Adição: saldo = saldo + valor
SEQUENCIAL++;         // Incremento: SEQUENCIAL = SEQUENCIAL + 1
```

### Operadores de Comparação
```java
if (valor > 100) { }  // Maior que
if (valor < 100) { }  // Menor que
```

---

## 7. String Formatting

```java
System.out.println(String.format("Agência: %d", this.agencia));
System.out.println(String.format("Saldo: %.2f", this.saldo));
```

**Formatadores:**
- `%d` - Inteiro (int)
- `%.2f` - Decimal com 2 casas (double)
- `%s` - String (texto)

---

## 8. Input/Output

```java
System.out.println("Saldo corrente: " + cc.getSaldo());
```

**Componentes:**
- `System.out.println()` - Imprime na tela e quebra linha
- `+` - Concatenação de strings

---

## 9. Instanciação de Objetos

```java
Conta cc = new Corrente();
Conta poupanca = new Poupanca();
```

**Processo:**
- `new` - Cria uma nova instância do objeto
- `Corrente()` - Chama o construtor da classe
- `Conta cc` - Declara variável do tipo Conta

---

## 10. Constantes Estáticas

```java
private static final int AGENCIA_PADRAO = 0;
```

**Modificadores:**
- `static` - Pertence à classe, não às instâncias
- `final` - Valor não pode ser alterado (constante)
- `AGENCIA_PADRAO` - Nomenclatura: MAIÚSCULA_COM_UNDERSCORE

**Acesso:**
```java
Conta.AGENCIA_PADRAO  // Acesso através do nome da classe
```

---

## 11. Arrays e Coleções (Conceitual)

O projeto não utiliza arrays ou coleções diretamente, mas pode ser estendido com:

```java
List<Conta> contas = new ArrayList<>();
contas.add(cc);
```

---

## 12. Comentários

```java
// Comentário de linha única

/*
   Comentário de múltiplas linhas
   pode ocupar vários parágrafos
*/
```

---

## 13. Convenções de Nomenclatura

| Elemento | Convenção | Exemplo |
|----------|-----------|---------|
| Classes | PascalCase | `Conta`, `Banco`, `Cliente` |
| Métodos | camelCase | `sacar()`, `depositar()`, `transferir()` |
| Atributos | camelCase | `nome`, `agencia`, `saldo` |
| Constantes | UPPER_CASE | `AGENCIA_PADRAO`, `SEQUENCIAL` |
| Packages | lowercase | `com.banco.conta` |

---

## 14. Tipos de Acesso

```java
public class Banco { }           // Acesso público
protected class Conta { }        // Não pode ser usado em classe
private String nome;             // Acesso privado
// sem modificador = package-private (mesma pasta)
```

---

## Resumo dos Tópicos Abordados

✓ Declaração de classes  
✓ Atributos e tipos de dados  
✓ Constructores  
✓ Métodos públicos e privados  
✓ Operadores aritméticos  
✓ Modificadores de acesso  
✓ Atributos estáticos  
✓ String formatting  
✓ Instanciação de objetos  
✓ Anotações (@Getter)  
✓ Concatenação de strings  

---

**Referências:**
- [Documentação oficial Java](https://docs.oracle.com/en/java/)
- [Lombok](https://projectlombok.org/)
- Tutorial de Java - Fundamentos
