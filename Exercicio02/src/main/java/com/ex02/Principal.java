package com.ex02;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        DAO dao = new DAO();
        dao.conectar();

        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Listar carros");
            System.out.println("2 - Inserir carro");
            System.out.println("3 - Atualizar carro");
            System.out.println("4 - Excluir carro");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpar o buffer do enter

            switch (opcao) {
                case 1: // listar
                    Carro[] carros = dao.getCarros();
                    if (carros != null) {
                        System.out.println("==== Lista de Carros ====");
                        for (Carro c : carros) {
                            System.out.println(c.toString());
                        }
                    } else {
                        System.out.println("Nenhum carro encontrado.");
                    }
                    break;

                case 2: // inserir
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Marca: ");
                    String marca = sc.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine();
                    System.out.print("Ano: ");
                    int ano = sc.nextInt();

                    Carro novoCarro = new Carro(id, marca, modelo, ano);
                    if (dao.inserirCarro(novoCarro)) {
                        System.out.println("Carro inserido com sucesso!");
                    } else {
                        System.out.println("Erro ao inserir carro.");
                    }
                    break;

                case 3: // atualizar
                    System.out.print("ID do carro a atualizar: ");
                    int idUpdate = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nova marca: ");
                    String novaMarca = sc.nextLine();
                    System.out.print("Novo modelo: ");
                    String novoModelo = sc.nextLine();
                    System.out.print("Novo ano: ");
                    int novoAno = sc.nextInt();

                    Carro carroAtualizado = new Carro(idUpdate, novaMarca, novoModelo, novoAno);
                    if (dao.atualizarCarro(carroAtualizado)) {
                        System.out.println("Carro atualizado com sucesso!");
                    } else {
                        System.out.println("Erro ao atualizar carro.");
                    }
                    break;

                case 4: // excluir
                    System.out.print("ID do carro a excluir: ");
                    int idDelete = sc.nextInt();
                    if (dao.excluirCarro(idDelete)) {
                        System.out.println("Carro excluído com sucesso!");
                    } else {
                        System.out.println("Erro ao excluir carro.");
                    }
                    break;

                case 5: // sair
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 5);

        dao.close();
        sc.close();
    }
}
