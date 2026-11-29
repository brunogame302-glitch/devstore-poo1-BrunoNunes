package br.com.devstore.model;

public class Vestuario extends Produto {
    private String tamanho;
    private String material;
    private double descontoPromocional;

    public Vestuario(int codigo, String nome, double precoBase, int quantidade,
                     String tamanho, String material, double descontoPromocional) {
        super(codigo, nome, precoBase, quantidade);
        setTamanho(tamanho);
        setMaterial(material);
        setDescontoPromocional(descontoPromocional);
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        if (tamanho == null || tamanho.trim().isEmpty()) {
            throw new IllegalArgumentException("O tamanho e obrigatorio (P, M, G, etc.).");
        }
        this.tamanho = tamanho.trim().toUpperCase();
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        if (material == null || material.trim().isEmpty()) {
            throw new IllegalArgumentException("O material e obrigatorio.");
        }
        this.material = material.trim();
    }

    public double getDescontoPromocional() {
        return descontoPromocional;
    }

    public void setDescontoPromocional(double descontoPromocional) {
        if (descontoPromocional < 0 || descontoPromocional > 100) {
            throw new IllegalArgumentException("O desconto deve estar entre 0% e 100%.");
        }
        this.descontoPromocional = descontoPromocional;
    }

    @Override
    public double calcularPrecoFinal() {
        return precoBase * (1.0 - (descontoPromocional / 100.0));
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
            " [Vestuario -> Tam: %s | Material: %s | Desconto: %.1f%%]",
            tamanho, material, descontoPromocional
        );
    }
}