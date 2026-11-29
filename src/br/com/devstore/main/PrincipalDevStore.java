package br.com.devstore.main;

import br.com.devstore.model.Produto;
import br.com.devstore.model.Vestuario;
import br.com.devstore.service.GerenciadorEstoque;
import java.util.Scanner;

public class PrincipalDevStore {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorEstoque estoque = new GerenciadorEstoque(50);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== DEVSTORE - MODULO 01 ===");
            System.out.println("1. Cadastrar Produto Comum");
            System.out.println("2. Cadastrar Item de Vestuario");
            System.out.println("3. Buscar Produto por Codigo");
            System.out.println("4. Listar Produtos");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opcao: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine().trim());

                switch (opcao) {
                    case 1 -> {
                        System.out.print("Codigo: ");
                        int codigo = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Nome: ");
                        String nome = scanner.nextLine();
                        System.out.print("Preco base: ");
                        double preco = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                        System.out.print("Quantidade: ");
                        int qtd = Integer.parseInt(scanner.nextLine().trim());

                        Produto p = new Produto(codigo, nome, preco, qtd);
                        if (estoque.cadastrarProduto(p)) {
                            System.out.println("Produto cadastrado com sucesso!");
                        } else {
                            System.out.println("Nao foi possivel cadastrar (codigo duplicado ou estoque cheio).");
                        }
                    }
                    case 2 -> {
                        System.out.print("Codigo: ");
                        int codigo = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Nome: ");
                        String nome = scanner.nextLine();
                        System.out.print("Preco base: ");
                        double preco = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                        System.out.print("Quantidade: ");
                        int qtd = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Tamanho (P/M/G): ");
                        String tamanho = scanner.nextLine();
                        System.out.print("Material: ");
                        String material = scanner.nextLine();
                        System.out.print("Desconto promocional (%): ");
                        double desconto = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));

                        Vestuario v = new Vestuario(codigo, nome, preco, qtd, tamanho, material, desconto);
                        if (estoque.cadastrarProduto(v)) {
                            System.out.println("Vestuario cadastrado com sucesso!");
                        } else {
                            System.out.println("Nao foi possivel cadastrar (codigo duplicado ou estoque cheio).");
                        }
                    }
                    case 3 -> {
                        System.out.print("Digite o codigo para busca: ");
                        int codigoBusca = Integer.parseInt(scanner.nextLine().trim());
                        Produto encontrado = estoque.buscarProdutoPorCodigo(codigoBusca);
                        if (encontrado != null) {
                            System.out.println("Encontrado: " + encontrado);
                        } else {
                            System.out.println("Produto com codigo " + codigoBusca + " nao encontrado.");
                        }
                    }
                    case 4 -> estoque.listarProdutos();
                    case 0 -> System.out.println("Encerrando o sistema...");
                    default -> System.out.println("Opcao invalida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: digite um numero valido.");
            } catch (IllegalArgumentException e) {
                System.out.println("Erro de validacao: " + e.getMessage());
            }
        }

        scanner.close();
    }
}