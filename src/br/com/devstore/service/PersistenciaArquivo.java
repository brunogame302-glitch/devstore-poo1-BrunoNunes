package br.com.devstore.service;

import br.com.devstore.model.Eletronico;
import br.com.devstore.model.Produto;
import br.com.devstore.model.Vestuario;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Locale;

public class PersistenciaArquivo {
    private static final String CAMINHO_PADRAO = "estoque_devstore.csv";

    public static void salvarEstoque(GerenciadorEstoque estoque) throws IOException {
        salvarEstoque(estoque, CAMINHO_PADRAO);
    }

    public static void salvarEstoque(GerenciadorEstoque estoque, String caminhoArquivo) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(caminhoArquivo))) {
            for (Produto p : estoque.getProdutos()) {
                if (p instanceof Vestuario v) {
                    writer.write(String.format(
                        Locale.US,
                        "VESTUARIO;%d;%s;%.2f;%d;%s;%s;%.2f",
                        v.getCodigo(),
                        limparCampo(v.getNome()),
                        v.getPrecoBase(),
                        v.getQuantidade(),
                        limparCampo(v.getTamanho()),
                        limparCampo(v.getMaterial()),
                        v.getDescontoPromocional()
                    ));
                    writer.newLine();
                } else if (p instanceof Eletronico e) {
                    writer.write(String.format(
                        Locale.US,
                        "ELETRONICO;%d;%s;%.2f;%d;%s;%d",
                        e.getCodigo(),
                        limparCampo(e.getNome()),
                        e.getPrecoBase(),
                        e.getQuantidade(),
                        limparCampo(e.getMarca()),
                        e.getMesesGarantia()
                    ));
                    writer.newLine();
                }
            }
        }
    }

    public static int carregarEstoque(GerenciadorEstoque estoque) throws IOException {
        return carregarEstoque(estoque, CAMINHO_PADRAO);
    }

    public static int carregarEstoque(GerenciadorEstoque estoque, String caminhoArquivo) throws IOException {
        File arquivo = new File(caminhoArquivo);
        if (!arquivo.exists()) {
            return 0;
        }

        int carregados = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                linha = linha.trim();
                if (linha.isEmpty()) {
                    continue;
                }
                String[] partes = linha.split(";");
                String tipo = partes[0].trim().toUpperCase();

                if ("VESTUARIO".equals(tipo) && partes.length >= 8) {
                    int codigo = Integer.parseInt(partes[1].trim());
                    String nome = partes[2].trim();
                    double precoBase = Double.parseDouble(partes[3].trim());
                    int quantidade = Integer.parseInt(partes[4].trim());
                    String tamanho = partes[5].trim();
                    String material = partes[6].trim();
                    double desconto = Double.parseDouble(partes[7].trim());

                    Produto p = new Vestuario(codigo, nome, precoBase, quantidade, tamanho, material, desconto);
                    if (estoque.cadastrarProduto(p)) {
                        carregados++;
                    }
                } else if ("ELETRONICO".equals(tipo) && partes.length >= 7) {
                    int codigo = Integer.parseInt(partes[1].trim());
                    String nome = partes[2].trim();
                    double precoBase = Double.parseDouble(partes[3].trim());
                    int quantidade = Integer.parseInt(partes[4].trim());
                    String marca = partes[5].trim();
                    int garantia = Integer.parseInt(partes[6].trim());

                    Produto p = new Eletronico(codigo, nome, precoBase, quantidade, marca, garantia);
                    if (estoque.cadastrarProduto(p)) {
                        carregados++;
                    }
                }
            }
        }
        return carregados;
    }

    private static String limparCampo(String texto) {
        return texto == null ? "" : texto.replace(";", ",");
    }
}