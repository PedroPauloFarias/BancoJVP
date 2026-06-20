package model;

import java.util.ArrayList;
import java.util.List;

public class Banco {

    private String nome;
    private List<Agencia> agencias;

    public Banco(String nome) {
        this.agencias = new ArrayList<>();
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public List<Agencia> getAgencias() {
        return agencias;
    }

    public void adicionarAgencia(Agencia agencia) {
        this.agencias.add(agencia);
    }
}
