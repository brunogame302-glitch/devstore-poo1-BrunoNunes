package br.com.devstore.service;

import br.com.devstore.model.Produto;

public class MapaGalpao {
    private Produto[][] grade;
    private int corredores;
    private int prateleiras;

    public MapaGalpao(int corredores, int prateleiras) {
        if (corredores <= 0 || prateleiras <= 0) {
            throw new IllegalArgumentException("Dimensoes do galpao devem ser maiores que zero.");
        }
        this.corredores = corredores;
        this.prateleiras = prateleiras;
        this.grade = new Produto[corredores][prateleiras];
    }

    public boolean alocarProduto(int corredor, int prateleira, Produto produto) {
        if (!posicaoValida(corredor, prateleira) || produto == null) {
            return false;
        }
        if (grade[corredor][prateleira] != null) {
            return false; // Vaga ja ocupada
        }
        grade[corredor][prateleira] = produto;
        return true;
    }

    public Produto consultarPosicao(int corredor, int prateleira) {
        if (!posicaoValida(corredor, prateleira)) {
            return null;
        }
        return grade[corredor][prateleira];
    }

    public boolean posicaoValida(int corredor, int prateleira) {
        return corredor >= 0 && corredor < corredores && prateleira >= 0 && prateleira < prateleiras;
    }

    public void exibirMapa() {
        System.out.println("\n=== MAPA DO GALPAO (" + corredores + "x" + prateleiras + ") ===");
        for (int i = 0; i < corredores; i++) {
            System.out.print("Corredor " + i + ": ");
            for (int j = 0; j < prateleiras; j++) {
                if (grade[i][j] == null) {
                    System.out.print("[  VAZIO  ] ");
                } else {
                    System.out.printf("[Cod:%d-%s] ", grade[i][j].getCodigo(), grade[i][j].getNome());
                }
            }
            System.out.println();
        }
    }
}