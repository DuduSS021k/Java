package atividade;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Animal pet = null;

        System.out.println("=== TAMAGOTCHI ===");
        System.out.println("Escolha seu animal:");
        System.out.println("1 - Cachorro");
        System.out.println("2 - Gato");
        System.out.println("3 - Papagaio");
        System.out.print("Opção: ");
        int escolha = sc.nextInt();

        if (escolha == 1) {
            pet = new Cachorro();
        } else if (escolha == 2) {
            pet = new Gato();
        } else if (escolha == 3) {
            pet = new Papagaio();
        } else {
            System.out.println("Opção inválida!");
            System.exit(0);
        }

        System.out.println("\nVocê adotou um " + pet.tipo + "!");
        int opcao;

        do {
            System.out.println("\nO que deseja fazer?");
            System.out.println("1 - Brincar");
            System.out.println("2 - Dormir");
            System.out.println("3 - Comer");
            System.out.println("4 - Tomar banho");
            System.out.println("5 - Ir ao médico");
            System.out.println("6 - Ver status");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            if (opcao == 1) pet.brincar();
            else if (opcao == 2) pet.dormir();
            else if (opcao == 3) pet.comer();
            else if (opcao == 4) pet.tomarBanho();
            else if (opcao == 5) pet.irAoMedico();
            else if (opcao == 6) pet.mostrarStatus();
            else if (opcao == 0) System.out.println("Encerrando o jogo...");
            else System.out.println("Opção inválida!");

            if (!pet.estaVivo()) {
                System.out.println("💀 Fim do jogo. Seu pet faleceu.");
                break;
            }

        } while (opcao != 0);

        sc.close();
    }
}
