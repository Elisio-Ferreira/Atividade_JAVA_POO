import Classes.ContaCorrente;
import Classes.ContaEmpresarial;
import Classes.ContaPoupanca;
import Enuns.ModalidadePagamento;

public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente("Joao", 10000, 2000);
        ContaEmpresarial ce = new ContaEmpresarial("Maria", 15000, "123456789", "Empresa X", 5000);
        ContaPoupanca cp = new ContaPoupanca("Carlos", 8000, 0.02);

        cc.transferir(cp, 1000);

        cc.processarPagamento(2000, ModalidadePagamento.PIX);
        ce.processarPagamento(3000, ModalidadePagamento.BOLETO);

        System.out.println("Saldo Conta Corrente: " + cc.getSaldo());
        System.out.println("Saldo Conta Empresarial: " + ce.getSaldo());
        System.out.println("Saldo Conta Poupanca: " + cp.getSaldo());
    }
}
