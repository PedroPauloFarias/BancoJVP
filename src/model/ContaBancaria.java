package model;

import java.util.ArrayList;
import java.util.List;

public abstract class ContaBancaria {

    private String numero;
    private double saldo;
    private Cliente titular;
    private List<Transacao> transacoes;
    private List<Cartao> cartoes;

    public ContaBancaria(String numero, double saldo, Cliente titular) {
        this.transacoes = new ArrayList<>();
        this.cartoes = new ArrayList<>();
        this.numero = numero;
        this.saldo = saldo;
        this.titular = titular;

    }

    public String getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public Cliente getTitular() {
        return titular;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            Transacao t = new Transacao(TipoTransacao.DEPOSITO, valor, "Deposito em dinheiro");
            this.registrarTransacao(t);
        }
    }

    public boolean sacar(double valor) {
        if (valor > this.saldo) {
            return false;
        }
        Transacao t = new Transacao(TipoTransacao.SAQUE, valor, "Saque em especie");
        this.registrarTransacao(t);
        return true;
    }

    public boolean transferir(ContaBancaria destino, double valor) {
        if (valor > this.saldo) {
            Transacao t = new Transacao(TipoTransacao.TRANFERENCIA, valor, "Tentativa de tranferencia falhou");
            this.registrarTransacao(t);
            return false;
        }
        this.saldo -= valor;
        Transacao t = new Transacao(TipoTransacao.TRANFERENCIA, valor, "Tranferencia para a conta: " + destino.getNumero());
        this.registrarTransacao(t);
        destino.depositar(valor);
        return true;
    }

    public void exibirExtrato() {
        System.out.println("Conta: " + this.numero);
        System.out.println("Saldo atual: " + this.saldo);
        for (Transacao t : this.transacoes) {
            System.out.println(t);
        }
    }

    public void adicionarCartao(Cartao novoCartao) {
        this.cartoes.add(novoCartao);
    }

    public void registrarTransacao(Transacao t) {
        this.transacoes.add(t);
    }
}
