package Classes;

import Enuns.ModalidadePagamento;
import Interface.Pagamento;

public class ContaCorrente extends Conta implements Pagamento {

    private double limiteChequeEspecial;

    public ContaCorrente(String titular, double saldo, double limite) {
        super(titular, saldo);
        this.limiteChequeEspecial = limite;
    }

    @Override
    public void exibirTipoConta() {
        System.out.println("Conta Corrente");
    }

    @Override
    public void processarPagamento(double valor, ModalidadePagamento modalidade) {

        double juros = valor * 0.02; // 2%
        double total = valor + juros;

        switch (modalidade) {
            case PIX:
                if (valor <= 5000) sacar(total);
                else System.out.println("Limite PIX excedido");
                break;

            case CREDITO:
                if (valor <= 20000) sacar(total);
                else System.out.println("Limite crédito excedido");
                break;

            case BOLETO:
                if (valor > 0) sacar(total);
                else System.out.println("Valor inválido");
                break;
        }
    }
}
