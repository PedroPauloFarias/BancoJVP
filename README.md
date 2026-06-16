# 🏦 Sistema Bancário em Java

Projeto desenvolvido para praticar lógica de programação, Programação Orientada a Objetos (POO), Collections, Herança, Polimorfismo, Classes Abstratas e boas práticas de desenvolvimento utilizando Java.

O objetivo deste projeto é simular um sistema bancário simples através de uma aplicação de console, permitindo ao desenvolvedor praticar conceitos fundamentais da linguagem Java e estruturação de software.

---

# 🎯 Objetivos do Projeto

Este projeto foi criado para desenvolver habilidades em:

* Lógica de Programação
* Programação Orientada a Objetos (POO)
* Encapsulamento
* Herança
* Polimorfismo
* Classes Abstratas
* Enumerações (Enums)
* Collections (`List`)
* Organização de código em camadas
* Regras de negócio
* Git e GitHub Flow

---

# 🚀 Funcionalidades

## Clientes

* Cadastro de clientes
* Consulta de clientes
* Validação de CPF

## Contas

* Criação de Conta Corrente
* Criação de Conta Poupança
* Consulta de saldo
* Encerramento de conta

## Movimentações

* Depósito
* Saque
* Transferência PIX
* Pagamento de boletos
* Consulta de extrato

## Cartões

* Emissão de cartão de débito
* Emissão de cartão de crédito

---

# 🌳 Estrutura do Projeto

```text
sistema-bancario-java/
│
├── README.md
│
├── src/
│   │
│   ├── application/
│   │   └── Main.java
│   │
│   ├── model/
│   │   │
│   │   ├── Banco.java
│   │   ├── Agencia.java
│   │   ├── Cliente.java
│   │   │
│   │   ├── ContaBancaria.java
│   │   ├── ContaCorrente.java
│   │   └── ContaPoupanca.java
│   │   │
│   │   ├── Cartao.java
│   │   ├── TipoCartao.java
│   │   │
│   │   ├── Transacao.java
│   │   └── TipoTransacao.java
│   │
│   ├── service/
│   │   └── TransacaoService.java
│   │
│   ├── repository/
│   │   └── ContaRepository.java
│   │
│   └── util/
│       └── ValidadorCPF.java
│
└── docs/
    └── uml.png
```

---

# 🏛️ Modelo de Negócio

```text
Banco
│
├── Agência 0001
│   │
│   ├── Conta Corrente
│   │   ├── Cliente
│   │   ├── Cartões
│   │   └── Transações
│   │
│   └── Conta Poupança
│       ├── Cliente
│       ├── Cartões
│       └── Transações
│
└── Agência 0002
    │
    ├── Conta Corrente
    └── Conta Poupança
```

---

# 📦 Principais Classes

```text
Banco
│
├── Agencia
│
├── Cliente
│
├── ContaBancaria (Abstrata)
│   ├── ContaCorrente
│   └── ContaPoupanca
│
├── Cartao
│
├── Transacao
│
├── TipoCartao (Enum)
│
├── TipoTransacao (Enum)
│
└── TransacaoService
```

---

# 📊 Diagrama UML

<img width="2807" height="2658" alt="mermaid-diagram" src="https://github.com/user-attachments/assets/0ec5aac6-43d1-41f4-894d-70fc75679705" />

```mermaid
classDiagram

class Main {
    +main(args: String[])$
}

class Banco {
    -nome: String
    -agencias: List~Agencia~

    +adicionarAgencia(agencia: Agencia) void
}

class Agencia {
    -numero: String
    -nome: String
    -contas: List~ContaBancaria~

    +adicionarConta(conta: ContaBancaria) void
    +buscarConta(numero: String) ContaBancaria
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

    +depositar(valor: double) void
    +sacar(valor: double) boolean
    +transferir(destino: ContaBancaria, valor: double) boolean
    +exibirExtrato() void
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
}

class TipoCartao {
    <<enumeration>>

    DEBITO
    CREDITO
}

class Transacao {
    -data: LocalDateTime
    -valor: double
    -descricao: String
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
    +realizarPix() boolean$
    +pagarBoleto() boolean$
}

Banco "1" o-- "*" Agencia

Agencia "1" o-- "*" ContaBancaria

ContaBancaria <|-- ContaCorrente
ContaBancaria <|-- ContaPoupanca

ContaBancaria --> Cliente

ContaBancaria *-- Cartao

ContaBancaria *-- Transacao

Cartao --> TipoCartao

Transacao --> TipoTransacao
```

---

# 🔄 Fluxo de Execução do Sistema

Ao iniciar a aplicação, o usuário terá acesso ao menu principal.

```text
=================================
      BANCO JAVA DIGITAL
=================================

1 - Criar Cliente
2 - Criar Conta
3 - Depositar
4 - Sacar
5 - Transferir PIX
6 - Consultar Saldo
7 - Consultar Extrato
8 - Listar Contas
9 - Encerrar Conta
0 - Sair

Escolha uma opção:
```

---

## 1 - Criar Cliente

```text
Digite o nome:
> Pedro Paulo

Digite o CPF:
> 12345678901

Cliente criado com sucesso!
```

---

## 2 - Criar Conta

```text
Digite o CPF do cliente:
> 12345678901

Cliente encontrado: Pedro Paulo

Escolha o tipo da conta:

1 - Conta Corrente
2 - Conta Poupança

Opção:
> 1
```

Resultado:

```text
Conta criada com sucesso!

Banco: 001
Agência: 0001
Conta: 000001
```

---

## 3 - Depositar

```text
Digite a conta:
> 000001

Digite o valor:
> 500
```

Resultado:

```text
Depósito realizado com sucesso!

Saldo atual:
R$ 500,00
```

---

## 4 - Sacar

```text
Digite a conta:
> 000001

Digite o valor:
> 100
```

Resultado:

```text
Saque realizado com sucesso!

Saldo atual:
R$ 400,00
```

Ou:

```text
Saldo insuficiente.
```

---

## 5 - Transferir PIX

```text
Conta origem:
> 000001

Conta destino:
> 000002

Valor:
> 50
```

Resultado:

```text
PIX realizado com sucesso.
```

Ou:

```text
Conta destino não encontrada.
```

Ou:

```text
Saldo insuficiente.
```

---

## 6 - Consultar Saldo

```text
Digite a conta:
> 000001
```

Resultado:

```text
Titular: Pedro Paulo

Conta: 000001

Saldo:
R$ 350,00
```

---

## 7 - Consultar Extrato

```text
Digite a conta:
> 000001
```

Resultado:

```text
=========== EXTRATO ===========

DEPÓSITO         R$ 500,00
SAQUE            R$ 100,00
PIX              R$  50,00

Saldo Atual:
R$ 350,00
```

---

## 8 - Listar Contas

```text
=========== CONTAS ===========

000001 - Pedro Paulo
000002 - Maria Silva
000003 - João Souza
```

---

## 9 - Encerrar Conta

```text
Digite a conta:
> 000001
```

Caso a conta possua saldo:

```text
Não é possível encerrar uma conta com saldo.
```

Caso não possua saldo:

```text
Conta encerrada com sucesso.
```

---

## 0 - Sair

```text
Encerrando sistema...

Obrigado por utilizar o Banco Java Digital.
```

---

# 🔁 Fluxo Principal

```text
INICIAR SISTEMA

Enquanto usuário não escolher sair

    Exibir Menu

    Ler Opção

    Executar Operação Correspondente

Fim Enquanto

ENCERRAR SISTEMA
```

---

# 🌿 Git Flow

```text
main
│
├── feature/cliente
├── feature/agencia
├── feature/conta-bancaria
├── feature/cartao
├── feature/transacoes
├── feature/pix
└── feature/menu-console
```

---

# 🎯 Melhorias Futuras

* Persistência em JSON
* Persistência em Arquivos
* Persistência em Banco de Dados
* API REST com Spring Boot
* Interface Web
* Docker
* Swagger
* JUnit
* Testcontainers
* CI/CD com GitHub Actions

---

# 👨‍💻 Autor

Pedro Paulo

Projeto desenvolvido para fins de estudo, prática de lógica de programação e Programação Orientada a Objetos utilizando Java.

## Uso de Inteligência Artificial

A Inteligência Artificial Generativa foi utilizada exclusivamente como ferramenta de apoio para:

* Estruturação da documentação;
* Organização do README;
* Sugestões de modelagem UML;
* Planejamento inicial do projeto.

Toda a implementação, codificação, regras de negócio e desenvolvimento do sistema são de responsabilidade do autor.

```
```
