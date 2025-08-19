package model;

public class Jogo {
    private String titulo;
    private double preco;
    private int estoque;
    private String plataforma;

    public Jogo(String titulo, double preco, int estoque, String plataforma) {
        this.titulo = titulo;
        this.preco = preco;
        this.estoque = estoque;
        this.plataforma = plataforma;
    }

    public String getTitulo() {
        return titulo;
    }

    public double getPreco() {
        return preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public boolean temEstoque() {
        return estoque > 0;
    }

    public void reduzirEstoque() {
        if (estoque > 0) {
            estoque--;
        }
    }

    public void exibirDetalhes() {
        System.out.println("Jogo: " + titulo + " | Preço: R$" + preco + " | Plataforma: " + plataforma);
    }
}