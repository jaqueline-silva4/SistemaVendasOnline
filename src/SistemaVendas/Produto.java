package SistemaVendas;

public class Produto {
	
	private int id;
	private String nome;
	private double preco;
	private String estoque;
	private String descricao;
	
	public Produto(int id, String nome, double preco, String estoque, String descricao) {
		
		this.id = id++;
		this.nome = nome;
		this.preco = preco;
		this.estoque = estoque;
		this.descricao = descricao;
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		if(id>0) {
			this.id = id;
		} else {
			System.out.println("ID inválido!");
		}
	}

	public String getNome() {
		return this.nome;
	}

	public void setNome(String nome) {
		if(nome != null && !nome.isEmpty()) {
			this.nome = nome;
		} else {
			System.out.println("Nome inválido!");
		}
	}

	public double getPreco() {
		return this.preco;
	}

	public void setPreco(double preco) {
		if(preco > 0) {
			this.preco = preco;
		} else {
			System.out.println("Preço inválido!");
		}
	}

	public String getEstoque() {
		return this.estoque;
	}

	public void setEstoque(String estoque) {
		if(estoque != null && !estoque.isEmpty()) {
			this.estoque = estoque;
		} else {
			System.out.println("Estoque inválido!");
		}
	}

	public String getDescricao() {
		return this.descricao;
	}

	public void setDescricao(String descricao) {
		if(descricao != null && !descricao.isEmpty()) {
			this.descricao = descricao;
		} else {
			System.out.println("Descrição inválida!");
		}
	}
	
	public void atualizarEstoque() {
		System.out.println("Estoque atualizado do produto: " + nome + " com sucesso.");
	}
	
	public void exibirInformacoes() {
		System.out.println("Nome: " + nome);
		System.out.println("Preço: " + preco);
		System.out.println("Estoque: " + estoque);
		System.out.println("Descrição: " + descricao);
	}

	
	
	
	

}
