package br.com.sistemadevenda.entity;

public class ItemPedido {

	private Produto produto;
	private int quantidade;

	public ItemPedido(Produto produtos, int quantidade) {
		this.produto = produtos;
		this.quantidade = quantidade;
	}

	public double subtotal() {
		return this.quantidade * produto.getValor();
	}
	
	public String toString() {
		return String.format("%-5d %-15s %,12.2f %,12.2f", quantidade, produto.getNome(), produto.getValor(), subtotal());
	}
	
	

}
