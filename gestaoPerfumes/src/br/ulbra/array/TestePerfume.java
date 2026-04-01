package br.ulbra.array;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class TestePerfume {

    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);
        ArrayList<String> perfumes = new ArrayList<>();
        ArrayList<String> copiaOriginal = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\n===== MENU PERFUMES =====");
            System.out.println("1. Cadastrar Perfume");
            System.out.println("2. Alterar Perfume");
            System.out.println("3. Excluir Perfume");
            System.out.println("4. Listar Perfumes");
            System.out.println("5. Quantidade de Perfumes");
            System.out.println("6. Limpar Lista");
            System.out.println("7. Pesquisar Perfume");
            System.out.println("8. Ordenar Lista");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            opcao = ler.nextInt();
            ler.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Digite o nome do perfume: ");
                    String nome = ler.nextLine();
                    perfumes.add(nome);
                    System.out.println("Perfume cadastrado!");
                    break;

                case 2:
                    System.out.print("Digite o nome do perfume que deseja alterar: ");
                    String antigo = ler.nextLine();

                    if (perfumes.contains(antigo)) {
                        System.out.print("Digite o novo nome: ");
                        String novo = ler.nextLine();

                        int indice = perfumes.indexOf(antigo);
                        perfumes.set(indice, novo);

                        System.out.println("Perfume alterado!");
                    } else {
                        System.out.println("Perfume não encontrado.");
                    }
                    break;

                case 3:
                    System.out.print("Digite o perfume que deseja excluir: ");
                    String excluir = ler.nextLine();

                    if (perfumes.contains(excluir)) {
                        System.out.print("Tem certeza? (S/N): ");
                        String confirm = ler.nextLine();

                        if (confirm.equalsIgnoreCase("S")) {
                            perfumes.remove(excluir);
                            System.out.println("Perfume removido!");
                        } else {
                            System.out.println("Operação cancelada.");
                        }
                    } else {
                        System.out.println("Perfume não encontrado.");
                    }
                    break;

                case 4:
                    System.out.println("\nLista de perfumes:");
                    for (String p : perfumes) {
                        System.out.println("- " + p);
                    }
                    break;

                case 5:
                    System.out.println("Total de perfumes: " + perfumes.size());
                    break;

                case 6:
                    System.out.print("Tem certeza que deseja limpar tudo? (S/N): ");
                    String confirm = ler.nextLine();

                    if (confirm.equalsIgnoreCase("S")) {
                        perfumes.clear();
                        System.out.println("Lista limpa!");
                    } else {
                        System.out.println("Operação cancelada.");
                    }
                    break;

                case 7:
                    System.out.print("Digite o nome do perfume: ");
                    String busca = ler.nextLine();

                    if (perfumes.contains(busca)) {
                        System.out.println("Perfume encontrado!");
                    } else {
                        System.out.println("Perfume NÃO encontrado.");
                    }
                    break;

                case 8:
                    copiaOriginal.clear();
                    copiaOriginal.addAll(perfumes);

                    Collections.sort(perfumes);

                    System.out.println("\nLista ordenada:");
                    for (String p : perfumes) {
                        System.out.println("- " + p);
                    }

                    System.out.println("\nLista original:");
                    for (String p : copiaOriginal) {
                        System.out.println("- " + p);
                    }
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

    }
}
