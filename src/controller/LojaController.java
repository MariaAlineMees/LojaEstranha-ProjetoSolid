package controller;

import model.Cliente;
import model.Compra;
import model.Jogo;
import service.*;
import view.LojaView;

public class LojaController {
    private LojaView view;
    private EstoqueService estoqueService;
    private EmailService emailService;
    private Pagamento pagamento;

    private Jogo jogo1 = new Jogo("Super Mario", 150, 5, "Nintendo");
    private Jogo jogo2 = new Jogo("Zelda", 200, 3, "Nintendo");
    private Cliente cliente = new Cliente("Lucas", "lucas@email.com");

    public LojaController() {
        view = new LojaView();
        estoqueService = new EstoqueService();
        emailService = new EmailService();
        pagamento = new PagamentoCartao();
    }

    public void iniciarLoja() {
        int opcao = 0;

        while (opcao != 3) {
            view.mostrarMenu();
            opcao = view.lerOpcao();

            switch (opcao) {
                case 1 -> processarCompra(jogo1);
                case 2 -> processarCompra(jogo2);
                case 3 -> view.mostrarMensagem("Saindo do sistema...");
                default -> view.mostrarMensagem("Opção inválida, tente novamente!");
            }
        }

        view.fecharScanner();
    }

    private void processarCompra(Jogo jogo) {
        if (jogo.temEstoque()) {
            Compra compra = new Compra(cliente, jogo);
            pagamento.processar(jogo.getPreco());
            estoqueService.atualizarEstoque(jogo);
            emailService.enviarEmailCompra(cliente, jogo);
            emailService.enviarConfirmacao(cliente);
        } else {
            view.mostrarMensagem("Jogo esgotado!");
        }
    }
}