package SistemaVendas;

import java.time.LocalDate;
import java.util.ArrayList;

public class Pedido {
	
	private int id = 1;
	private LocalDate data;
	private String status;
	private Cliente cliente;
	private Pagamento pagamento;
	private ArrayList<ItemPedido> itens = new ArrayList<>();
	
	public Pedido(int id, LocalDate data, String status) {
		super();
		this.id = id++;
		this.data = LocalDate.now();
		this.status = status;
		this.itens = new ArrayList<>();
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

	public LocalDate getData() {
		return this.data;
	}

	public void setData(LocalDate data) {
		this.data = data;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		if(status != null && !status.isEmpty()) {
			this.status = status;
		} else {
			System.out.println("Status inválido!");
		}
	}

	public Cliente getCliente() {
		return this.cliente;
	}

	public void setCliente(Cliente cliente) {
		if(cliente != null) {
			this.cliente = cliente;
		} else {
			System.out.println("Cliente inválido!");
		}
	}

	public Pagamento getPagamento() {
		return this.pagamento;
	}

	public void setPagamento(Pagamento pagamento) {
		if(pagamento != null) {
			this.pagamento = pagamento;
		} else {
			System.out.println("Pagamento inválido!");
		}
	}

	public ArrayList<ItemPedido> getItens() {
		return this.itens;
	}

	public void setItens(ArrayList<ItemPedido> itens) {
		if(itens != null) {
			this.itens = itens;
		} else {
			System.out.println("Itens inválidos!");
		}
	}
	
	public void adicionarProduto(ItemPedido item) {
        if (item != null) {
            itens.add(item);
            System.out.println("Produto adicionado ao pedido com sucesso!");
        } else {
            System.out.println("Item inválido!");
        }
    }
	
		
	
    public double calcularTotalPedido() {
        double total = 0;
        for (ItemPedido itemPedido : itens) {
            total += itemPedido.calcularSubTotal();
        }
        return total;
    }

    public void confirmarPedido() {
        this.status = "CONFIRMADO";
        System.out.println("Pedido confirmado com sucesso!");
    }

    public void cancelar() {
        this.status = "CANCELADO";
        System.out.println("Pedido cancelado.");
    }

}

	


	
	
	
	
	


