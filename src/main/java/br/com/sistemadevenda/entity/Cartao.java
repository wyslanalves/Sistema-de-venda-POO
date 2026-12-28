package br.com.sistemadevenda.entity;

public class Cartao implements FormaDePagamento{

	private final int parcelas;

    public Cartao(int parcelas) {
        if (parcelas < 1) {
            throw new IllegalArgumentException("O número de parcelas deve ser no mínimo 1");
        }
        this.parcelas = parcelas;
    }

    @Override
    public void pagar(double valor) {
        double valorParcela = valor / parcelas;
        System.out.printf("Cartão: %dx de R$ %.2f%n", parcelas, valorParcela);
    }
}
