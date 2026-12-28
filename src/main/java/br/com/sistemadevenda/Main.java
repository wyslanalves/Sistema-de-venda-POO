package br.com.sistemadevenda;

import java.util.ArrayList;
import java.util.Scanner;

import br.com.sistemadevenda.entity.Cartao;
import br.com.sistemadevenda.entity.Cliente;
import br.com.sistemadevenda.entity.Dinheiro;
import br.com.sistemadevenda.entity.FormaDePagamento;
import br.com.sistemadevenda.entity.ItemPedido;
import br.com.sistemadevenda.entity.PIX;
import br.com.sistemadevenda.entity.Pedido;
import br.com.sistemadevenda.entity.Produto;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Cliente> clientes = new ArrayList<>();
        ArrayList<Produto> produtos = new ArrayList<>();
        String opcao = "";

        while (!opcao.equals("0")) {
            System.out.println();
            System.out.println("====================================");
            System.out.println("  MENU PRINCIPAL");
            System.out.println("====================================");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Cadastrar produto");
            System.out.println("3 - Realizar venda");
            System.out.println();
            System.out.println("0 - Sair");
            System.out.println("------------------------------------");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    String continuar;
                    do {
                        System.out.println();
                        System.out.println("====================================");
                        System.out.println("  CADASTRO DE CLIENTE");
                        System.out.println("====================================");
                        System.out.print("Nome do cliente: ");
                        String nomeCliente = scanner.nextLine();
                        Cliente cliente = new Cliente(nomeCliente);
                        clientes.add(cliente);

                        System.out.println();
                        System.out.println("Cliente " + nomeCliente + " cadastrado com sucesso!");

                        do {
                            System.out.println();
                            System.out.println("1 - Cadastrar outro cliente");
                            System.out.println("2 - Listar clientes");
                            System.out.println("3 - Voltar ao início");
                            System.out.print("Escolha uma opção: ");
                            continuar = scanner.nextLine();

                            if (continuar.equals("2")) {
                                System.out.println();
                                System.out.println("====================================");
                                System.out.println("  LISTA DE CLIENTES");
                                System.out.println("====================================");
                                for (Cliente c : clientes) {
                                    System.out.println("Cliente: " + c.getNome());
                                }
                            }
                        } while (continuar.equals("2"));

                    } while (continuar.equals("1"));
                    break;

                case "2":
                    do {
                        System.out.println();
                        System.out.println("====================================");
                        System.out.println("  CADASTRO DE PRODUTO");
                        System.out.println("====================================");
                        System.out.print("Nome do produto: ");
                        String nomeProduto = scanner.nextLine();
                        System.out.print("Quantidade: ");
                        int quantidade = Integer.parseInt(scanner.nextLine());
                        System.out.print("Valor: ");
                        double valor = Double.parseDouble(scanner.nextLine().replace(",", "."));

                        Produto produto = new Produto(nomeProduto, quantidade, valor);
                        produtos.add(produto);

                        System.out.println();
                        System.out.println("Produto " + nomeProduto + " cadastrado com sucesso!");

                        do {
                            System.out.println();
                            System.out.println("1 - Cadastrar outro produto");
                            System.out.println("2 - Listar produtos");
                            System.out.println("3 - Voltar ao início");
                            System.out.print("Escolha uma opção: ");
                            continuar = scanner.nextLine();

                            if (continuar.equals("2")) {
                                System.out.println();
                                System.out.println("====================================");
                                System.out.println("  LISTA DE PRODUTOS");
                                System.out.println("====================================");
                                for (Produto p : produtos) {
                                    System.out.println(p.getNome() + " | Qtd: " + p.getQuantidade() + " | R$ " + p.getValor());
                                }
                            }
                        } while (continuar.equals("2"));

                    } while (continuar.equals("1"));
                    break;

                case "3":
                    if (clientes.isEmpty() || produtos.isEmpty()) {
                        System.out.println();
                        System.out.println("Cadastre pelo menos um cliente e um produto antes de vender.");
                        break;
                    }

                    do {
                        ArrayList<ItemPedido> itens = new ArrayList<>();

                        System.out.println();
                        System.out.println("====================================");
                        System.out.println("  REALIZAR VENDA");
                        System.out.println("====================================");
                        System.out.println("Clientes:");
                        for (int i = 0; i < clientes.size(); i++) {
                            System.out.println((i + 1) + " - " + clientes.get(i).getNome());
                        }
                        System.out.print("Escolha o cliente: ");
                        int numCliente = Integer.parseInt(scanner.nextLine());

                        if (numCliente < 1 || numCliente > clientes.size()) {
                            System.out.println("Cliente inválido!");
                        } else {
                            Cliente clienteVenda = clientes.get(numCliente - 1);
                            Pedido pedido = new Pedido(clienteVenda, itens);
                            String maisProdutos;

                            do {
                                System.out.println();
                                System.out.println("Produtos:");
                                for (int i = 0; i < produtos.size(); i++) {
                                    Produto p = produtos.get(i);
                                    System.out.println((i + 1) + " - " + p.getNome() + " | Qtd: " + p.getQuantidade() + " | R$ " + p.getValor());
                                }
                                System.out.print("Escolha o produto: ");
                                int numProduto = Integer.parseInt(scanner.nextLine());
                                System.out.print("Quantidade: ");
                                int qtdVenda = Integer.parseInt(scanner.nextLine());

                                System.out.println();
                                if (numProduto < 1 || numProduto > produtos.size()) {
                                    System.out.println("Produto inválido!");
                                } else if (qtdVenda < 1) {
                                    System.out.println("Quantidade inválida!");
                                } else if (qtdVenda > produtos.get(numProduto - 1).getQuantidade()) {
                                    System.out.println("Estoque insuficiente!");
                                } else {
                                    Produto produtoVenda = produtos.get(numProduto - 1);
                                    itens.add(new ItemPedido(produtoVenda, qtdVenda));
                                    produtoVenda.setQuantidade(produtoVenda.getQuantidade() - qtdVenda);
                                    System.out.println(produtoVenda.getNome() + " adicionado!");
                                }

                                System.out.println();
                                System.out.println("1 - Continuar selecionando");
                                System.out.println("2 - Visualizar compra");
                                System.out.print("Escolha uma opção: ");
                                maisProdutos = scanner.nextLine();

                                if (!maisProdutos.equals("1") && !itens.isEmpty()) {
                                    System.out.println();
                                    System.out.println("====================================");
                                    System.out.println("  RESUMO DA COMPRA");
                                    System.out.println("====================================");
                                    pedido.listarItens();

                                    do {
                                        System.out.println();
                                        System.out.println("1 - Continuar selecionando");
                                        System.out.println("2 - Escolher forma de pagamento");
                                        System.out.print("Escolha uma opção: ");
                                        maisProdutos = scanner.nextLine();
                                    } while (!maisProdutos.equals("1") && !maisProdutos.equals("2"));
                                }
                            } while (maisProdutos.equals("1"));

                            System.out.println();
                            if (itens.isEmpty()) {
                                System.out.println("Nenhum produto selecionado. Venda cancelada.");
                            } else {
                                boolean pago = false;
                                while (!pago) {
                                    System.out.println();
                                    System.out.println("Forma de pagamento:");
                                    System.out.println("1 - PIX");
                                    System.out.println("2 - Cartão");
                                    System.out.println("3 - Dinheiro");
                                    System.out.print("Escolha uma opção: ");
                                    String opcaoPagamento = scanner.nextLine();

                                    try {
                                        FormaDePagamento forma = null;

                                        switch (opcaoPagamento) {
                                            case "1":
                                                System.out.print("Chave PIX: ");
                                                forma = new PIX(scanner.nextLine());
                                                break;
                                            case "2":
                                                System.out.print("Número de parcelas: ");
                                                forma = new Cartao(Integer.parseInt(scanner.nextLine()));
                                                break;
                                            case "3":
                                                System.out.print("Valor recebido: ");
                                                forma = new Dinheiro(Double.parseDouble(scanner.nextLine().replace(",", ".")));
                                                break;
                                            default:
                                                System.out.println("Opção inválida!");
                                        }

                                        if (forma != null) {
                                            pedido.pagar(forma);
                                            pago = true;
                                            System.out.println("Venda finalizada!");
                                        }
                                    } catch (NumberFormatException e) {
                                        System.out.println("Digite um número válido!");
                                    } catch (IllegalArgumentException e) {
                                        System.out.println(e.getMessage());
                                    }
                                }
                            }
                        }

                        System.out.println();
                        System.out.println("1 - Realizar outra venda");
                        System.out.println("2 - Voltar ao início");
                        System.out.print("Escolha uma opção: ");
                        continuar = scanner.nextLine();
                    } while (continuar.equals("1"));
                    break;

                case "0":
                    System.out.println("Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida");
            }
        }

        scanner.close();
    }
}