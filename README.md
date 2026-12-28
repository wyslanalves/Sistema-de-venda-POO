# 🛒 Sistema de Venda

![Java](https://img.shields.io/badge/Java-11-orange)
![Maven](https://img.shields.io/badge/Maven-build-blue)
![Status](https://img.shields.io/badge/status-em%20desenvolvimento-yellow)

Sistema de vendas no console, feito em Java puro para praticar Programação Orientada a Objetos. Você cadastra clientes e produtos, monta um pedido com vários itens e escolhe a forma de pagamento.

## Funcionalidades

- Menu principal com cadastro de cliente, cadastro de produto e realização de venda
- Cadastro e listagem de clientes
- Cadastro e listagem de produtos, com quantidade em estoque e valor
- Venda com vários produtos no mesmo pedido
- Verificação e baixa do estoque a cada produto adicionado
- Resumo da compra com o subtotal de cada item, o desconto e o total a pagar, com a opção de continuar selecionando produtos
- Desconto de 5% em compras acima de R$ 100 e abaixo de R$ 300, e de 10% a partir de R$ 300
- Pagamento por PIX, cartão (com parcelas) ou dinheiro (com troco)
- Valores com vírgula ou ponto (`250,00` ou `250.00`)

## Como executar

Você precisa do JDK 11 ou mais novo e do Maven.

```bash
mvn compile
java -cp target/classes br.com.sistemadevenda.Main
```

No Eclipse: botão direito em `Main.java` > **Run As > Java Application**.

Os dados ficam só na memória: ao sair do programa, os cadastros são perdidos.

## Estrutura

```text
src/main/java/br/com/sistemadevenda
├── Main.java                  # Menus e leitura dos dados no console
└── entity
    ├── Cliente.java           # Nome do cliente
    ├── Produto.java           # Nome, quantidade em estoque e valor
    ├── ItemPedido.java        # Produto, quantidade vendida e subtotal
    ├── Pedido.java            # Cliente, itens, total, desconto e pagamento
    ├── FormaDePagamento.java  # Interface com o método pagar
    ├── PIX.java               # Pagamento com chave PIX
    ├── Cartao.java            # Pagamento parcelado
    └── Dinheiro.java          # Pagamento com troco
```

## Conceitos praticados

- Classes, objetos e construtores
- Encapsulamento com atributos privados
- Associação entre objetos: um `Pedido` tem um `Cliente` e uma lista de `ItemPedido`, e cada `ItemPedido` tem um `Produto`
- Interface e polimorfismo: `PIX`, `Cartao` e `Dinheiro` implementam `FormaDePagamento`. O método `pagar` do `Pedido` recebe essa interface e passa o total para ela, sem precisar saber qual forma foi escolhida
- Coleções com `List` e `ArrayList`
- Tratamento de exceções no pagamento

## Dificuldades e aprendizados

### Entender por que criar a classe `ItemPedido`

No começo eu tinha só a classe `Pedido`. Quando eu criava um pedido e queria colocar outro produto, ele não mantinha o histórico dos produtos que eu ia adicionando, e demorei para entender por que precisava de mais uma classe.

O que entendi: a quantidade vendida não é uma informação do produto nem do pedido, e sim da ligação entre os dois. O `ItemPedido` guarda qual produto foi vendido e em que quantidade, e o `Pedido` guarda uma lista desses itens. Assim, cada produto adicionado vira um novo item na lista e nenhum se perde.

### Usar o `Scanner` na `Main` para realizar a venda

Consegui montar o menu principal, o cadastro de clientes e o cadastro de produtos. Já na opção 3, realizar venda, tive dificuldade e busquei ajuda. É a parte que junta tudo: escolher o cliente, adicionar vários produtos, conferir o estoque, mostrar o resumo e receber o pagamento.

A estrutura das classes `Cliente`, `Produto`, `ItemPedido` e `Pedido` eu consegui fazer.

## ⏱️ Tempo de trabalho

**6 horas**

## Autor

Feito por [Wyslan Alves](https://github.com/wyslanalves).
