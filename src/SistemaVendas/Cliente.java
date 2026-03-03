package SistemaVendas;

import java.util.ArrayList;

public class Cliente {
	
	private int id = 1;
	private String nome;
	private String contato;
	private String email;
	private ArrayList<Endereco> enderecos = new ArrayList<>();
	private ArrayList<Pedido> pedidos = new ArrayList<>();
	
	public Cliente(int id, String nome, String contato, String email, ArrayList<Endereco> enderecos) {
		
		this.id = id++;
		this.nome = nome;
		this.contato = contato;
		this.email = email;
		this.enderecos = new ArrayList<>();
		this.pedidos = new ArrayList<>();
		
		
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		if(id > 0) {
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

	public String getContato() {
		return this.contato;
	}

	public void setContato(String contato) {
		if(contato != null && contato.isEmpty()) {
			this.contato = contato;
		} else {
			System.out.println("Contato inválido!");
		}
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		if(email != null && !email.isEmpty()) {
			this.email = email;
		} else {
			System.out.println("Email inválido!");
		}
	}

	public ArrayList<Endereco> getEnderecos() {
		return this.enderecos;
	}

	public void setEnderecos(ArrayList<Endereco> enderecos) {
		if(enderecos != null && !enderecos.isEmpty()) {
			this.enderecos = enderecos;
		} else {
			System.out.println("Endereço inválido!");
		}
	}
	
	public void realizarPedido(Pedido pedido) {
	    if (pedido != null) {
	        pedidos.add(pedido);
	        System.out.println("Pedido " + pedido.getStatus() + " realizado com sucesso!");
	    } else {
	        System.out.println("Pedido inválido!");
	    }
	}

	public void listarPedidos() {
	    if (pedidos.isEmpty()) {
	        System.out.println("Cliente " + nome + " não possui pedidos adicionados.");
	    } else {
	        System.out.println("\nPedidos adicionados do cliente " + nome + ":");
	        for (Pedido pedido : pedidos) {
	            System.out.println(" - Pedido ID: " + pedido.getId() + " | Status: " + pedido.getStatus());
	        }
	    }
	}

	

}
