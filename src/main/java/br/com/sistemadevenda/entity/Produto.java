package br.com.sistemadevenda.entity;

public class Produto {

	private String nome;
	private int quantidade;
	private double valor;
	
	public Produto(String nome, int quantidade, double valor) {
		this.nome = nome;
		this.quantidade = quantidade;
		this.valor = valor;
	}

	public double getValor() {
		return valor;
	}

	public int getQuantidade() {
		return quantidade;
	}
	public void setQuantidade(int quantidade) {
	    this.quantidade = quantidade;
	}

	public String getNome() {
		return nome;
	}

	public void setValor(double valor) {
		this.valor = valor;
	}	
	
	
	
	
}
