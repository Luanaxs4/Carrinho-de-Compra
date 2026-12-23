# Carrinho de Compras em Java

Projeto desenvolvido para a disciplina de **Estrutura de Dados** do curso de **Sistemas de Informação** na **Universidade Presbiteriana Mackenzie**

A aplicação implementa uma versão simplificada de um carrinho de compras utilizando **Listas Lineares (`ArrayList`)**, **Programação Orientada a Objetos** e leitura de arquivos com **Java IO**

## Funcionalidades

- Leitura da base de dados de produtos a partir do arquivo `PRODUTOS.txt`.
- Armazenamento dos produtos em um `ArrayList<Produto>`.
- Busca de produtos por código em um loop interativo no terminal (digite `0` para encerrar).
- Validação de código do produto e quantidade informada pelo usuário.
- Cálculo automático de subtotal por item, subtotal geral, desconto (10%) e total final da compra.
- Exibição formatada do carrinho de compras.

## Estrutura do Projeto

- `Produto.java`: representa um produto do estoque (`codigo`, `descricao`, `preco`).
- `ItemCompra.java`: representa um item adicionado ao carrinho (`produto`, `quantidade`), com métodos para exibir o item e calcular o subtotal.
- `Carrinho.java`: gerencia a lista de `ItemCompra` e o percentual de desconto, calculando subtotal, valor do desconto e total.
- `Main.java`: contém o método `main()` com leitura do arquivo e a interação com o usuário.
- `PRODUTOS.txt`: base de dados dos produtos no formato `Código; Descrição do produto; Preço unitário`.

### Exemplo de `PRODUTOS.txt`

```text
12345;Tesoura Molin 17Cm Blue Titanium;25.67
67890;Conjunto Geométrico Super Molin C/4;17.39
56478;Caderno Universitário Espiral 200 Fls;32.11
```

## Como Executar

1. Certifique-se de ter o **JDK** instalado na sua máquina.
2. Clone o repositório e acesse a pasta do projeto.
3. Verifique se o arquivo `PRODUTOS.txt` está no mesmo diretório de execução.
4. Compile os arquivos Java:
   ```bash
   javac *.java
