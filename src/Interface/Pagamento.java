package Interface;

import Enuns.ModalidadePagamento;

public interface Pagamento {
    void processarPagamento(double valor, ModalidadePagamento modalidade);
}
