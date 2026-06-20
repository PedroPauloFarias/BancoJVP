package service;

import model.ContaBancaria;
import model.TipoTransacao;
import model.Transacao;

public class TransacaoService {

    public static boolean realizarPix(ContaBancaria origem, ContaBancaria destino, double valor) {
        return origem.transferir(destino, valor);
    }

    public static boolean pagarBoleto(ContaBancaria conta, double valor) {
        if (conta.sacar(valor)) {
            Transacao t = new Transacao(TipoTransacao.BOLETO, valor, "Pagamento de boleto efetuado");
            conta.registrarTransacao(t);
            return true;
        }
        return false;
    }
}
