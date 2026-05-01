package Classes;

import Enuns.ModalidadePagamento;
import Interface.Pagamento;

public class ContaEmpresarial extends Conta implements Pagamento {

    private String cnpj;
    private double limiteCredito;
    private String nomeEmpresa;

    public ContaEmpresarial(String titular, double saldo, String cnpj, String nomeEmpresa, double limiteCredito) {
        super(titular, saldo);
        this.cnpj = cnpj;
        this.nomeEmpresa = nomeEmpresa;
        this.limiteCredito = limiteCredito;
    }

    @Override
    public void exibirTipoConta() {
        System.out.println("Conta Empresarial");
    }

    @Override
    public void processarPagamento(double valor, ModalidadePagamento modalidade) {

        double juros = valor * 0.01; // 1%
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
