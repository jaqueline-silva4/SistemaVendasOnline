package SistemaVendas;

import java.time.LocalDate;

public class Pagamento {
	
	public enum TipoPagamento {
	    CARTAO_DE_CREDITO, CARTAO_DE_DEBITO, PIX, BOLETO
	}
	
	public enum StatusAtual {
	    PENDENTE, ENCAMINHADO, CONCLUIDO, CANCELADO
	}

	
	private int idPagamento;
	private double valor;
	private LocalDate dataPagamento;
	private TipoPagamento formaPagamento;
	private StatusAtual status;

	public Pagamento(int idPagamento, double valor, LocalDate dataPagamento, TipoPagamento formaPagamento, StatusAtual status) {
		
		this.idPagamento = idPagamento;
	    this.valor = valor;
	    this.dataPagamento = LocalDate.now();
	    this.formaPagamento = formaPagamento;
	    this.status = status;
	}

	public int getIdPagamento() {
		return this.idPagamento;
	}

	public void setIdPagamento(int idPagamento) {
		if(idPagamento > 0) {
			this.idPagamento = idPagamento;
		}
	}

	public double getValor() {
		return this.valor;
	}

	public void setValor(double valor) {
		if(valor > 0) {
			this.valor = valor;
		} else {
			System.out.println("Valor inválido!");
		}
	}

	public LocalDate getDataPagamento() {
		return this.dataPagamento;
	}

	public void setDataPagamento(LocalDate dataPagamento) {
		this.dataPagamento = dataPagamento;
	}

	public TipoPagamento getFormaPagamento() {
		return formaPagamento;
	}

	public StatusAtual getStatus() {
		return status;
	}
	
	public void processarPagamento() {
		System.out.println("Processando pagamento de R$ " + valor + " via " + formaPagamento);
		this.status = StatusAtual.CONCLUIDO;
	}
	
	public void realizarPagamento() {
		System.out.println("Pagamento realizado no valor de R$ " + valor);
	}

	
	

}
