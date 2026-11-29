package br.com.devstore.util;

public class ProdutoNaoEncontradoException extends Exception {
    public ProdutoNaoEncontradoException(int codigo) {
        super("Produto com codigo " + codigo + " nao encontrado no estoque.");
    }

    public ProdutoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}