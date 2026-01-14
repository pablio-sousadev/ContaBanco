# DIO - Trilha Java Básico

Este repositório contém a resolução do **Desafio de Projeto** proposto pela plataforma **DIO (Digital Innovation One)**, dentro do **Bootcamp Backend Java**. O objetivo principal é consolidar os conhecimentos de sintaxe Java através da simulação de uma conta bancária via terminal.

## 📝 Descrição do Desafio

O desafio consiste em exercitar todo o conteúdo apresentado no módulo de **Sintaxe** codificando o seguinte cenário:
O sistema deve receber dados de uma conta bancária através do terminal, armazenar essas informações em variáveis e, ao final, exibir uma mensagem formatada confirmando a criação da conta.

### Requisitos:
1. Criar o projeto `ContaBanco`.
2. Implementar a classe `ContaTerminal.java`.
3. Utilizar a classe `Scanner` para receber entradas do usuário.
4. Realizar a saída dos dados utilizando concatenação ou o método `String.concat()`.

## 🚀 Funcionalidades

* **Interação via Terminal:** Solicita de forma amigável os dados do usuário.
* **Armazenamento de Dados:** Utiliza tipos específicos para cada informação (int, String, double).
* **Processamento de Mensagem:** Gera uma mensagem de boas-vindas personalizada com os dados inseridos.
* **UX Melhorada:** Implementação de um pequeno delay na exibição das mensagens para simular o processamento do sistema.

## 📋 Tabela de Atributos

| Atributo | Tipo | Exemplo |
| :--- | :--- | :--- |
| **Numero** | Inteiro | `1021` |
| **Agencia** | Texto | `067-8` |
| **Nome Cliente** | Texto | `MARIO ANDRADE` |
| **Saldo** | Decimal | `237.48` |

## 🛠️ Tecnologias

* **Java 25**
* **Scanner API** (para entrada de dados)
* **IntelliJ IDEA** (IDE utilizada)

## 💻 Como Executar o Programa

1.  Certifique-se de ter o Java instalado em sua máquina.
2.  Clone o repositório:
    ```bash
    git clone [https://github.com/pablio-sousadev/ContaBanco.git](https://github.com/pablio-sousadev/ContaBanco.git)
    ```
3.  Acesse o diretório do projeto:
    ```bash
    cd ContaBanco/src
    ```
4.  Compile o código:
    ```bash
    javac ContaTerminal.java
    ```
5.  Execute o programa:
    ```bash
    java ContaTerminal
    ```

---
Desenvolvido por **Pablio Sousa** no Bootcamp de Back-End Java da DIO.
