# DevStore - Programacao Orientada a Objetos I (POO1)

Sistema de gerenciamento de estoque, mapeamento fisico de galpao em matriz 2D, calculo polimorfico de precos e tributos, persistencia em CSV e relatorios gerenciais em Java.

## Arquitetura de Pacotes

- `br.com.devstore.model`: `Produto` (classe abstrata), `Vestuario`, `Eletronico`.
- `br.com.devstore.service`: `GerenciadorEstoque`, `MapaGalpao`, `PersistenciaArquivo`, `RelatorioService`.
- `br.com.devstore.util`: `Tributavel`, `ProdutoNaoEncontradoException`, `EstoqueInsuficienteException`.
- `br.com.devstore.main`: `PrincipalDevStore`.

## Principais Conceitos de POO Aplicados

- **Encapsulamento e Validacao:** atributos protegidos/privados com validacoes em getters/setters e construtores.
- **Heranca, Abstracao e Polimorfismo:** `Produto` abstrato com `calcularPrecoFinal()` sobrescrito por `Vestuario` e `Eletronico`.
- **Interfaces:** contrato `Tributavel` (`calcularTributo()`) implementado por categorias tributaveis.
- **Estruturas de Dados:** `ArrayList` para gerenciamento dinamico do estoque e matriz 2D (`Produto[][]`) para corredores e prateleiras do galpao.
- **Excecoes Personalizadas e Persistencia:** tratamento de erros de dominio e leitura/escrita em `estoque_devstore.csv`.

## Compilacao e Execucao (JDK 21+)

Na raiz do repositorio:

```powershell
javac -d bin src\br\com\devstore\util\*.java src\br\com\devstore\model\*.java src\br\com\devstore\service\*.java src\br\com\devstore\main\*.java
java -cp bin br.com.devstore.main.PrincipalDevStore