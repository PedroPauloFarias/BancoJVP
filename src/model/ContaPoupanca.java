package model;

public class ContaPoupanca extends ContaBancaria {


    private double taxaRendimento = 0.5;

    public ContaPoupanca(String numero, double saldo, Cliente titular) {
        super(numero, saldo, titular);

    }

    public double getTaxaRendimento() {
        return taxaRendimento;
    }


    public void render() {
        double rendimento;
        rendimento = getSaldo() * taxaRendimento;
        this.depositar(rendimento);
    }
}
