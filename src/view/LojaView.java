package view;

import java.util.Scanner;

public class LojaView {
    private Scanner scanner = new Scanner(System.in);

    public void mostrarMenu() {
        System.out.println("\n===== MENU ESTRANHO =====");
        System.out.println("1 - Comprar Super Mario");
        System.out.println("2 - Comprar Zelda");
        System.out.println("3 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    public int lerOpcao() {
        return scanner.nextInt();
    }

    public void mostrarMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    public void fecharScanner() {
        scanner.close();
    }
}
