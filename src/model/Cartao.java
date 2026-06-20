package model;

public class Cartao {

    private String numero;
    private TipoCartao tipo;
    private double limite;

    public Cartao(String numero, TipoCartao tipo, double limite) {
        this.numero = numero;
        this.tipo = tipo;
        this.limite = limite;
    }

    public String getNumero() {
        return numero;
    }

    public TipoCartao getTipo() {
        return tipo;
    }

    public void setTipo(TipoCartao tipo) {
        this.tipo = tipo;
    }

    public double getLimite() {
        return limite;
    }
}
