package br.com.devstore.service;

import br.com.devstore.model.Produto;
import br.com.devstore.util.EstoqueInsuficienteException;
import br.com.devstore.util.ProdutoNaoEncontradoException;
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
        try {
            buscarProdutoPorCodigo(produto.getCodigo());
            return false; // Ja existe produto com esse codigo
        } catch (ProdutoNaoEncontradoException e) {
            produtos.add(produto);
            return true;
        }
    }

    public Produto buscarProdutoPorCodigo(int codigo) throws ProdutoNaoEncontradoException {
        for (Produto p : produtos) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }
        throw new ProdutoNaoEncontradoException(codigo);
    }

    public void darBaixaEstoque(int codigo, int quantidadeSaida)
            throws ProdutoNaoEncontradoException, EstoqueInsuficienteException {
        if (quantidadeSaida <= 0) {
            throw new IllegalArgumentException("A quantidade de saida deve ser maior que zero.");
        }
        Produto p = buscarProdutoPorCodigo(codigo);
        if (p.getQuantidade() < quantidadeSaida) {
            throw new EstoqueInsuficienteException(
                "Saldo insuficiente para o produto " + p.getNome()
                + " (disponivel: " + p.getQuantidade() + ", solicitado: " + quantidadeSaida + ")."
            );
        }
        p.setQuantidade(p.getQuantidade() - quantidadeSaida);
    }

    public void reporEstoque(int codigo, int quantidadeEntrada) throws ProdutoNaoEncontradoException {
        if (quantidadeEntrada <= 0) {
            throw new IllegalArgumentException("A quantidade de entrada deve ser maior que zero.");
        }
        Produto p = buscarProdutoPorCodigo(codigo);
        p.setQuantidade(p.getQuantidade() + quantidadeEntrada);
    }

    public void removerProduto(int codigo) throws ProdutoNaoEncontradoException {
        Produto p = buscarProdutoPorCodigo(codigo);
        produtos.remove(p);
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