package model;

import java.util.ArrayList;
import java.util.List;

public class Agencia {

    private String numero;
    private String nome;
    private List<ContaBancaria> contas;

    public Agencia(String numero, String nome) {
        this.numero = numero;
        this.nome = nome;
        this.contas = new ArrayList<>();

    }

    public String getNumero() {
        return numero;
    }

    public String getNome() {
        return nome;
    }

    public List<ContaBancaria> getConta() {
        return contas;
    }

    public void adicionarConta(ContaBancaria conta) {
        this.contas.add(conta);
    }

    public ContaBancaria buscarConta(String numero) {
        for (ContaBancaria c : this.contas) {
            if (c.getNumero().equals(numero)) {
                return c;
            }
        }
        return null;
    }


}
