package model;

public class Compra {
    private Cliente cliente;
    private Jogo jogo;

    public Compra(Cliente cliente, Jogo jogo) {
        this.cliente = cliente;
        this.jogo = jogo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Jogo getJogo() {
        return jogo;
    }
}
