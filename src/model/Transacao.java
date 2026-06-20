package model;


import java.time.LocalDateTime;

public class Transacao {

    private  LocalDateTime data;
    private  TipoTransacao tipo;
    private double valor;
    private String descricao;

    public Transacao( TipoTransacao tipo, double valor, String descricao) {
        this.data = LocalDateTime.now();
        this.tipo = tipo;
        this.valor = valor;
        this.descricao = descricao;
    }

    public LocalDateTime getData() {
        return data;
    }

    public TipoTransacao getTipo() {
        return tipo;
    }

    public void setTipo(TipoTransacao tipo) {
        this.tipo = tipo;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString(){
        return this.data +
                " - " +
                this.tipo +
                " - " +
                this.descricao +
                ": R$ " + this.valor;
    }


}
