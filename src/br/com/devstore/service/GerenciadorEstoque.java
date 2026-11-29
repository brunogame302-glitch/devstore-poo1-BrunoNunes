package br.com.devstore.service;

import br.com.devstore.model.Produto;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorEstoque {
    private List<Produto> produtos;

    public GerenciadorEstoque() {
        this.produtos = new ArrayList<>();
    }

    public boolean cadastrarProduto(Produto produto) {
        if (produto == null) {
            return false;
        }
        if (buscarProdutoPorCodigo(produto.getCodigo()) != null) {
            return false;
        }
        produtos.add(produto);
        return true;
    }

    public Produto buscarProdutoPorCodigo(int codigo) {
        for (Produto p : produtos) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }
        return null;
    }

    public boolean darBaixaEstoque(int codigo, int quantidadeSaida) {
        if (quantidadeSaida <= 0) {
            throw new IllegalArgumentException("A quantidade de saida deve ser maior que zero.");
        }
        Produto p = buscarProdutoPorCodigo(codigo);
        if (p == null || p.getQuantidade() < quantidadeSaida) {
            return false;
        }
        p.setQuantidade(p.getQuantidade() - quantidadeSaida);
        return true;
    }

    public boolean reporEstoque(int codigo, int quantidadeEntrada) {
        if (quantidadeEntrada <= 0) {
            throw new IllegalArgumentException("A quantidade de entrada deve ser maior que zero.");
        }
        Produto p = buscarProdutoPorCodigo(codigo);
        if (p == null) {
            return false;
        }
        p.setQuantidade(p.getQuantidade() + quantidadeEntrada);
        return true;
    }

    public boolean removerProduto(int codigo) {
        Produto p = buscarProdutoPorCodigo(codigo);
        if (p == null) {
            return false;
        }
        return produtos.remove(p);
    }

    public void listarProdutos() {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado no estoque.");
            return;
        }
        System.out.println("\n--- PRODUTOS NO ESTOQUE (" + produtos.size() + " itens) ---");
        for (int i = 0; i < produtos.size(); i++) {
            System.out.println((i + 1) + ". " + produtos.get(i));
        }
    }

    public List<Produto> getProdutos() {
        return produtos;
    }
}