package br.com.devstore.model;

public abstract class Produto {
    protected int codigo;
    protected String nome;
    protected double precoBase;
    protected int quantidade;

    public Produto(int codigo, String nome, double precoBase, int quantidade) {
        setCodigo(codigo);
        setNome(nome);
        setPrecoBase(precoBase);
        setQuantidade(quantidade);
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        if (codigo <= 0) {
            throw new IllegalArgumentException("O codigo deve ser maior que zero.");
        }
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do produto e obrigatorio.");
        }
        this.nome = nome.trim();
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        if (precoBase < 0) {
            throw new IllegalArgumentException("O preco base nao pode ser negativo.");
        }
        this.precoBase = precoBase;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade nao pode ser negativa.");
        }
        this.quantidade = quantidade;
    }

    public abstract double calcularPrecoFinal();

    @Override
    public String toString() {
        return String.format(
            "[Codigo: %d | Nome: %s | Preco Base: R$ %.2f | Preco Final: R$ %.2f | Qtd: %d]",
            codigo, nome, precoBase, calcularPrecoFinal(), quantidade
        );
    }
}