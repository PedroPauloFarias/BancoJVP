package model;

public class ContaCorrente extends ContaBancaria {

    private double limiteChequeEspecial;

    public ContaCorrente(String numero, double saldo, Cliente titular, double limiteChequeEspecial) {
        super(numero, saldo, titular);
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    public double exebirSaldo() {
        double limiteDisponivel;
        if (getSaldo() < 0) {
            limiteDisponivel = limiteChequeEspecial + getSaldo();
        } else {
            limiteDisponivel = limiteChequeEspecial;
        }
        return limiteDisponivel;
    }


}
