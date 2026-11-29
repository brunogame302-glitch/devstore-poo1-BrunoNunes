package br.com.devstore.service;

import br.com.devstore.model.Eletronico;
import br.com.devstore.model.Produto;
import br.com.devstore.model.Vestuario;
import br.com.devstore.util.Tributavel;

public class RelatorioService {
    public void exibirResumoEstoque(GerenciadorEstoque estoque, MapaGalpao galpao) {
        double totalBruto = 0.0;
        double totalLiquido = 0.0;
        double totalTributos = 0.0;
        int qtdVestuario = 0;
        int qtdEletronico = 0;

        for (Produto p : estoque.getProdutos()) {
            totalBruto += p.getPrecoBase() * p.getQuantidade();
            totalLiquido += p.calcularPrecoFinal() * p.getQuantidade();

            if (p instanceof Tributavel t) {
                totalTributos += t.calcularTributo() * p.getQuantidade();
            }

            if (p instanceof Vestuario) {
                qtdVestuario++;
            } else if (p instanceof Eletronico) {
                qtdEletronico++;
            }
        }

        int vagasOcupadas = galpao.contarVagasOcupadas();
        int totalVagas = galpao.getTotalVagas();

        System.out.println("\n=== RELATORIO GERENCIAL - DEVSTORE ===");
        System.out.println("Total de SKUs cadastrados : " + estoque.getProdutos().size());
        System.out.println("  - Itens de Vestuario     : " + qtdVestuario);
        System.out.println("  - Itens Eletronicos      : " + qtdEletronico);
        System.out.printf("Valor total bruto (base)   : R$ %.2f%n", totalBruto);
        System.out.printf("Valor total liquido (final): R$ %.2f%n", totalLiquido);
        System.out.printf("Total estimado de tributos : R$ %.2f%n", totalTributos);
        System.out.println("Ocupacao do galpao         : " + vagasOcupadas + "/" + totalVagas + " vagas");
    }
}