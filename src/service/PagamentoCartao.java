package service;

public class PagamentoCartao implements Pagamento {
    @Override
    public void processar(double valor) {
        System.out.println("Pagamento de R$" + valor + " processado no cartão.");
    }
}