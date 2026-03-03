package SistemaVendas;

public class ItemPedido {
	
	private Produto produto;
	private int quantidade;
	private double precoUnitario;
	
	public ItemPedido(Produto produto, int quantidade, double precoUnitario) {
		
		this.produto = produto;
		this.quantidade = quantidade;
		this.precoUnitario = precoUnitario;
	}

	public Produto getProduto() {
		return this.produto;
	}

	public int getQuantidade() {
		return this.quantidade;
	}

	public void setQuantidade(int quantidade) {
		if(quantidade > 0) {
			this.quantidade = quantidade;
		} else {
			System.out.println("Quantidade inválida!");
		}
	}

	public double getPrecoUnitario() {
		return this.precoUnitario;
	}

	public void setPrecoUnitario(double precoUnitario) {
		if(precoUnitario > 0) {
			this.precoUnitario = precoUnitario;
		} else {
			System.out.println("Preço Unitário inválido!");
		}
	}
	
	public double calcularSubTotal() {
		return quantidade * precoUnitario;
		
		
	}
	
	
	
	

}
