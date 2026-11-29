package br.com.devstore.service;

import br.com.devstore.model.Produto;

public class GerenciadorEstoque {
    private Produto[] produtos;
    private int totalProdutos;

    public GerenciadorEstoque(int capacidadeMaxima) {
        if (capacidadeMaxima <= 0) {
            throw new IllegalArgumentException("A capacidade do estoque deve ser maior que zero.");
        }
        this.produtos = new Produto[capacidadeMaxima];
        this.totalProdutos = 0;
    }

    public boolean cadastrarProduto(Produto produto) {
        if (produto == null) {
            return false;
        }
        if (totalProdutos >= produtos.length) {
            return false;
        }
        if (buscarProdutoPorCodigo(produto.getCodigo()) != null) {
            return false;
        }
        produtos[totalProdutos] = produto;
        totalProdutos++;
        return true;
    }

    public Produto buscarProdutoPorCodigo(int codigo) {
        for (int i = 0; i < totalProdutos; i++) {
            if (produtos[i].getCodigo() == codigo) {
                return produtos[i];
            }
        }
        return null;
    }

    public void listarProdutos() {
        if (totalProdutos == 0) {
            System.out.println("Nenhum produto cadastrado no estoque.");
            return;
        }
        System.out.println("\n--- PRODUTOS NO ESTOQUE ---");
        for (int i = 0; i < totalProdutos; i++) {
            System.out.println((i + 1) + ". " + produtos[i]);
        }
    }

    public int getTotalProdutos() {
        return totalProdutos;
    }
}