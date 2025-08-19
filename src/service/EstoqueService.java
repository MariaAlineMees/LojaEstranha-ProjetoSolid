package service;

import model.Jogo;

public class EstoqueService {
    public void atualizarEstoque(Jogo jogo) {
        jogo.reduzirEstoque();
        System.out.println("Estoque atualizado: " + jogo.getEstoque() + " unidades restantes.");
    }
}
