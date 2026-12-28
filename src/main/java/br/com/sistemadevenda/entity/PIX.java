package br.com.sistemadevenda.entity;

public class PIX implements FormaDePagamento {

	private final String chave;

	public PIX(String chave) {
		this.chave = chave;
	}

	@Override
	public void pagar(double valor) {
		System.out.println("PIX de R$ " + valor + " enviado para a chave " + chave);
	}

}
