package service;

import model.Cliente;
import model.Jogo;

public class EmailService {
    public void enviarEmailCompra(Cliente cliente, Jogo jogo) {
        System.out.println("Email enviado para " + cliente.getEmail() + " sobre a compra de " + jogo.getTitulo());
    }

    public void enviarConfirmacao(Cliente cliente) {
        System.out.println("Email de confirmação enviado para " + cliente.getEmail());
    }
}