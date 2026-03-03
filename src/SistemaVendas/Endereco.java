package SistemaVendas;

public class Endereco {
	
	private int id = 1;
	private String rua;
	private String complemento;
	private String bairro;
	private String cep;
	private String cidade;
	
	public Endereco(int id, String rua, String complemento, String bairro, String cep, String cidade) {
		
		this.id = id++;
		this.rua = rua;
		this.complemento = complemento;
		this.bairro = bairro;
		this.cep = cep;
		this.cidade = cidade;
		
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

	public String getRua() {
		return this.rua;
	}

	public void setRua(String rua) {
		if(rua != null && !rua.isEmpty()) {
			this.rua = rua;
		} else {
			System.out.println("Rua inválida!");
		}
	}

	public String getComplemento() {
		return this.complemento;
	}

	public void setComplemento(String complemento) {
		if(complemento != null && !complemento.isEmpty()) {
			this.complemento = complemento;
		} else {
			System.out.println("Complemento inválido!");
		}
	}

	public String getBairro() {
		return this.bairro;
	}

	public void setBairro(String bairro) {
		if(bairro != null && !bairro.isEmpty()) {
			this.bairro = bairro;
		} else {
			System.out.println("Bairro inválido!");
		}
	}

	public String getCep() {
		return this.cep;
	}

	public void setCep(String cep) {
		if(cep != null && !cep.isEmpty()) {
			this.cep = cep;
		} else {
			System.out.println("CEP inválido!");
		}
	}

	public String getCidade() {
		return this.cidade;
	}

	public void setCidade(String cidade) {
		if(cidade != null && !cidade.isEmpty()) {
			this.cidade = cidade;
		} else {
			System.out.println("Cidade inválida!");
		}
	}
	
	
	
	

}
