package br.com.devstore.main;

import br.com.devstore.model.Eletronico;
import br.com.devstore.model.Produto;
import br.com.devstore.model.Vestuario;
import br.com.devstore.service.GerenciadorEstoque;
import br.com.devstore.service.MapaGalpao;
import br.com.devstore.service.PersistenciaArquivo;
import br.com.devstore.service.RelatorioService;
import br.com.devstore.util.EstoqueInsuficienteException;
import br.com.devstore.util.ProdutoNaoEncontradoException;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class PrincipalDevStore {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorEstoque estoque = new GerenciadorEstoque();
        MapaGalpao galpao = new MapaGalpao(4, 5);
        RelatorioService relatorio = new RelatorioService();

        try {
            int carregados = PersistenciaArquivo.carregarEstoque(estoque);
            if (carregados > 0) {
                System.out.println("Estoque carregado do arquivo: " + carregados + " produto(s).");
            }
        } catch (IOException e) {
            System.out.println("Aviso ao carregar arquivo de estoque: " + e.getMessage());
        }

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== DEVSTORE - MODULO 09 (FINAL) ===");
            System.out.println("1. Cadastrar Item de Vestuario");
            System.out.println("2. Cadastrar Eletronico");
            System.out.println("3. Buscar Produto por Codigo");
            System.out.println("4. Listar Produtos");
            System.out.println("5. Alocar Produto no Galpao (Matriz 2D)");
            System.out.println("6. Exibir Mapa do Galpao");
            System.out.println("7. Dar Baixa no Estoque (Venda)");
            System.out.println("8. Repor Estoque (Entrada)");
            System.out.println("9. Remover Produto");
            System.out.println("10. Salvar Estoque em Arquivo (CSV)");
            System.out.println("11. Recarregar Estoque do Arquivo (CSV)");
            System.out.println("12. Exibir Relatorio Gerencial");
            System.out.println("13. Buscar Produto por Nome");
            System.out.println("14. Listar Produtos Ordenados por Preco Final");
            System.out.println("0. Sair (Salvar automaticamente)");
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
                            System.out.println("Nao foi possivel cadastrar (codigo duplicado).");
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
                        System.out.print("Marca: ");
                        String marca = scanner.nextLine();
                        System.out.print("Garantia (meses): ");
                        int garantia = Integer.parseInt(scanner.nextLine().trim());

                        Produto e = new Eletronico(codigo, nome, preco, qtd, marca, garantia);
                        if (estoque.cadastrarProduto(e)) {
                            System.out.println("Eletronico cadastrado com sucesso!");
                        } else {
                            System.out.println("Nao foi possivel cadastrar (codigo duplicado).");
                        }
                    }
                    case 3 -> {
                        System.out.print("Digite o codigo para busca: ");
                        int codigoBusca = Integer.parseInt(scanner.nextLine().trim());
                        Produto encontrado = estoque.buscarProdutoPorCodigo(codigoBusca);
                        System.out.println("Encontrado: " + encontrado);
                    }
                    case 4 -> estoque.listarProdutos();
                    case 5 -> {
                        System.out.print("Codigo do produto a alocar: ");
                        int codAlocar = Integer.parseInt(scanner.nextLine().trim());
                        Produto prodAlocar = estoque.buscarProdutoPorCodigo(codAlocar);
                        System.out.print("Corredor (0 a 3): ");
                        int corredor = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Prateleira (0 a 4): ");
                        int prateleira = Integer.parseInt(scanner.nextLine().trim());

                        if (galpao.alocarProduto(corredor, prateleira, prodAlocar)) {
                            System.out.println("Produto alocado na posicao [" + corredor + "][" + prateleira + "]!");
                        } else {
                            System.out.println("Falha ao alocar: posicao invalida ou ja ocupada.");
                        }
                    }
                    case 6 -> galpao.exibirMapa();
                    case 7 -> {
                        System.out.print("Codigo do produto: ");
                        int cod = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Quantidade vendida (baixa): ");
                        int qtdSaida = Integer.parseInt(scanner.nextLine().trim());
                        estoque.darBaixaEstoque(cod, qtdSaida);
                        System.out.println("Baixa realizada com sucesso!");
                    }
                    case 8 -> {
                        System.out.print("Codigo do produto: ");
                        int cod = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Quantidade recebida (reposicao): ");
                        int qtdEntrada = Integer.parseInt(scanner.nextLine().trim());
                        estoque.reporEstoque(cod, qtdEntrada);
                        System.out.println("Estoque reposto com sucesso!");
                    }
                    case 9 -> {
                        System.out.print("Codigo do produto a remover: ");
                        int cod = Integer.parseInt(scanner.nextLine().trim());
                        estoque.removerProduto(cod);
                        System.out.println("Produto removido do estoque!");
                    }
                    case 10 -> {
                        PersistenciaArquivo.salvarEstoque(estoque);
                        System.out.println("Estoque salvo em estoque_devstore.csv!");
                    }
                    case 11 -> {
                        GerenciadorEstoque novoEstoque = new GerenciadorEstoque();
                        int qtdCarregada = PersistenciaArquivo.carregarEstoque(novoEstoque);
                        estoque.getProdutos().clear();
                        estoque.getProdutos().addAll(novoEstoque.getProdutos());
                        System.out.println("Recarregados " + qtdCarregada + " produto(s) do arquivo.");
                    }
                    case 12 -> relatorio.exibirResumoEstoque(estoque, galpao);
                    case 13 -> {
                        System.out.print("Digite parte do nome para buscar: ");
                        String termo = scanner.nextLine();
                        List<Produto> resultados = estoque.buscarProdutosPorNome(termo);
                        if (resultados.isEmpty()) {
                            System.out.println("Nenhum produto encontrado com \"" + termo + "\".");
                        } else {
                            System.out.println("\n--- RESULTADOS DA BUSCA (" + resultados.size() + ") ---");
                            for (Produto p : resultados) {
                                System.out.println(p);
                            }
                        }
                    }
                    case 14 -> estoque.listarOrdenadosPorPrecoFinal();
                    case 0 -> {
                        try {
                            PersistenciaArquivo.salvarEstoque(estoque);
                            System.out.println("Estoque salvo em estoque_devstore.csv. Encerrando...");
                        } catch (IOException e) {
                            System.out.println("Aviso: nao foi possivel salvar ao sair (" + e.getMessage() + ").");
                        }
                    }
                    default -> System.out.println("Opcao invalida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: digite um numero valido.");
            } catch (ProdutoNaoEncontradoException | EstoqueInsuficienteException e) {
                System.out.println("Erro de operacao: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Erro de validacao: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Erro de arquivo: " + e.getMessage());
            }
        }

        scanner.close();
    }
}