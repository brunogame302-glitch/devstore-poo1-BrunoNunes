package br.com.devstore.model;

public class Eletronico extends Produto {
    private String marca;
    private int mesesGarantia;

    public Eletronico(int codigo, String nome, double precoBase, int quantidade,
                      String marca, int mesesGarantia) {
        super(codigo, nome, precoBase, quantidade);
        setMarca(marca);
        setMesesGarantia(mesesGarantia);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("A marca e obrigatoria.");
        }
        this.marca = marca.trim();
    }

    public int getMesesGarantia() {
        return mesesGarantia;
    }

    public void setMesesGarantia(int mesesGarantia) {
        if (mesesGarantia < 0) {
            throw new IllegalArgumentException("A garantia nao pode ser negativa.");
        }
        this.mesesGarantia = mesesGarantia;
    }

    @Override
    public double calcularPrecoFinal() {
        // Acrescimo de 5% para garantia estendida acima de 12 meses
        if (mesesGarantia > 12) {
            return precoBase * 1.05;
        }
        return precoBase;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
            " [Eletronico -> Marca: %s | Garantia: %d meses]",
            marca, mesesGarantia
        );
    }
}