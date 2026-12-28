package br.com.sistemadevenda.entity;

public class Dinheiro implements FormaDePagamento{
	 private final double valorRecebido;

	    public Dinheiro(double valorRecebido) {
	        this.valorRecebido = valorRecebido;
	    }

	    @Override
	    public void pagar(double valor) {
	        if (valorRecebido < valor) {
	            throw new IllegalArgumentException("Valor recebido é insuficiente");
	        }
	        double troco = valorRecebido - valor;
	        System.out.printf("Pago em dinheiro. Troco: R$ %.2f%n", troco);
	    }

}
