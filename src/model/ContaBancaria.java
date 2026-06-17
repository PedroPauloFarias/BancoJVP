package model;

import java.util.ArrayList;
import java.util.List;

public abstract class ContaBancaria {

    private String numero;
    private double saldo;
    private Cliente titular;
    private List<String> transacoes;

    public ContaBancaria(String numero, double saldo, Cliente titular) {
        this.transacoes = new ArrayList<>();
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
            this.saldo += valor;
            this.transacoes.add("Deposito realizado: " + valor);
        }
    }

    public boolean sacar(double valor) {
        if (valor > this.saldo) {
            return false;
        }
        this.saldo -= valor;
        this.transacoes.add("Saque realizado: " + valor);
        return true;
    }

    public boolean transferir(ContaBancaria destino, double valor) {
        if (this.sacar(valor)) {
            destino.depositar(valor);
            this.transacoes.add("Transferencia para a conta: " + destino.getNumero() + " no valor: " + valor);
            return true;
        }
        this.transacoes.add("Tentativa de transferencia falhou: " + valor);
        return false;
    }

    public void exibirExtrato() {
        System.out.println("Conta: " + this.numero);
        System.out.println("Saldo atual: " + this.saldo);
        for (String t : this.transacoes) {
            System.out.println(t);
        }
    }
}
