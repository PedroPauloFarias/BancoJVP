Sistema Bancário em Java

Projeto desenvolvido para praticar lógica de programação, Programação Orientada a Objetos (POO), Collections, Herança, Polimorfismo e boas práticas de desenvolvimento utilizando Java.

 Objetivos do Projeto

Este projeto tem como objetivo simular um sistema bancário simples, permitindo ao desenvolvedor praticar conceitos fundamentais da linguagem Java.

Conceitos trabalhados

Classes e Objetos
Encapsulamento
Herança
Polimorfismo
Classes Abstratas
Enumerações (Enums)
Collections (List)
Tratamento de regras de negócio
Organização em camadas
Git e GitHub Flow

Funcionalidades

Criar cliente
Criar conta corrente
Criar conta poupança
Depositar valores
Sacar valores
Transferir via PIX
Consultar saldo
Consultar extrato
Emitir cartões
Pagar boletos
Encerrar conta

Estrutura do Projeto
src/
│
├── application/
│   └── Main.java
│
├── model/
│   ├── Cliente.java
│   ├── ContaBancaria.java
│   ├── ContaCorrente.java
│   ├── ContaPoupanca.java
│   ├── Cartao.java
│   ├── Banco.java
│   ├── Transacao.java
│   ├── TipoCartao.java
│   └── TipoTransacao.java
│
├── service/
│   └── TransacaoService.java
│
└── util/


 Diagrama UML

<img width="2807" height="2658" alt="mermaid-diagram" src="https://github.com/user-attachments/assets/0ec5aac6-43d1-41f4-894d-70fc75679705" />

classDiagram

class Main {
    +main(args: String[])$
}

class Banco {
    -nome: String
    -contas: List~ContaBancaria~

    +adicionarConta(conta: ContaBancaria) void
    +buscarConta(numero: String) ContaBancaria
    +listarContas() void
    +existeCpf(cpf: String) boolean
}

class Cliente {
    -nome: String
    -cpf: String

    +getNome() String
    +getCpf() String
}

class ContaBancaria {
    <<abstract>>

    -numero: String
    -saldo: double
    -titular: Cliente
    -cartoes: List~Cartao~
    -transacoes: List~Transacao~

    +depositar(valor: double) void
    +sacar(valor: double) boolean
    +transferir(destino: ContaBancaria, valor: double) boolean
    +registrarTransacao(t: Transacao) void
    +exibirExtrato() void

    +getSaldo() double
    +getNumero() String
}

class ContaCorrente {
    -limiteChequeEspecial: double
}

class ContaPoupanca {
    -taxaRendimento: double
    +render() void
}

class Cartao {
    -numero: String
    -tipo: TipoCartao
    -limite: double

    +getNumero() String
    +getTipo() TipoCartao
}

class TipoCartao {
    <<enumeration>>

    DEBITO
    CREDITO
}

class Transacao {
    -data: LocalDateTime
    -tipo: TipoTransacao
    -valor: double
    -descricao: String

    +toString() String
}

class TipoTransacao {
    <<enumeration>>

    DEPOSITO
    SAQUE
    PIX
    BOLETO
    TRANSFERENCIA
}

class TransacaoService {
    +realizarPix(origem: ContaBancaria, destino: ContaBancaria, valor: double) boolean$
    +pagarBoleto(conta: ContaBancaria, valor: double) boolean$
}

Main ..> Banco

Banco "1" o-- "0..*" ContaBancaria

ContaBancaria "1" --> "1" Cliente

ContaBancaria <|-- ContaCorrente
ContaBancaria <|-- ContaPoupanca

ContaBancaria "1" *-- "0..*" Cartao
ContaBancaria "1" *-- "0..*" Transacao

Cartao --> TipoCartao

Transacao --> TipoTransacao

Main ..> TransacaoService
TransacaoService ..> ContaBancaria

Backlog Inicial
Issue #1
Implementar entidade Cliente.
Issue #2
Implementar Conta Bancária.
Issue #3
Implementar PIX e Transferências.
Issue #4
Implementar Histórico de Transações.
Issue #5
Criar Interface de Console.

 Fluxo Git
main

feature/cliente
feature/conta-bancaria
feature/pix
feature/transacoes
feature/menu-console

Cada funcionalidade deve ser desenvolvida em sua própria branch e integrada via Pull Request.
