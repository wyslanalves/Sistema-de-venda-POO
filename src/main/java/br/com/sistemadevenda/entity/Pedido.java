package br.com.sistemadevenda.entity;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
	 
	private Cliente cliente;
	private List<ItemPedido> itemPedidos = new ArrayList<>();
	
	public Pedido(Cliente cliente, List<ItemPedido> itemPedidos) {
		this.cliente = cliente;
		this.itemPedidos = itemPedidos;
	}
	
	public double total() {
		double total = 0;
		
		for (ItemPedido item : itemPedidos) {
			total += item.subtotal();
		}
		
		return total;
	}
	
	public double desconto() {
	    double total = total();

	    if (total > 100 && total < 300) {
	        return total * 0.05;
	    }else if (total >= 300) {
	    	return total * 0.10;
	    }

	    return 0;
	}

	public double totalComDesconto() {
	    return total() - desconto();
	}
	
	public void pagar(FormaDePagamento forma) {
        forma.pagar(totalComDesconto());
    }

	public void listarItens() {
		System.out.println(String.format("Cliente: " +  cliente.getNome()));
		System.out.println("-".repeat(49));
		
		System.out.println(String.format("%-5s %-15s %12s %12s", "Qtd", "Nome","Valor unitario",  "Subtotal (R$)"));
		System.out.println("-".repeat(49));

		for (ItemPedido item : itemPedidos) {
			System.out.println(item);
		}
		
		System.out.println("-".repeat(49));
		System.out.println(String.format("%34s %,12.2f",   "Total(R$)", total()));
		
		System.out.println(String.format("%34s %,12.2f", "Desconto(R$)", desconto()));
		System.out.println(String.format("%34s %,12.2f", "Total a pagar(R$)", totalComDesconto()));
		
		
	}
	

}
