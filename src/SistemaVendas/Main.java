package SistemaVendas;

import java.time.LocalDate;
import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
	
	Endereco endereco1 = new Endereco(1, "Rua Bastiana", "Casa", "Centro", "66000000", "Sobral");
	Endereco endereco2 = new Endereco(1, "Rua da Mata", "Apartamento", "Jardim", "66000000", "Sobral");
	
	ArrayList<Endereco> enderecos = new ArrayList<>();
	enderecos.add(endereco1);
	enderecos.add(endereco2);
	
	
	Cliente cliente1 = new Cliente(1, "Jaqueline Miranda", "92222-9999", "jaqueline@email.com", enderecos);
	
	Produto produto1 = new Produto(1, "Notebook", 2100.00, "Em estoque: 10 unidades", "Samsung");
	Produto produto2 = new Produto(2, "Fone de ouvido", 120.00, "Em estoque: 5 unidades", "Sem fio");
	
	ItemPedido item1 = new ItemPedido(produto1, 1, 120.00);
	ItemPedido item2 = new ItemPedido(produto2, 2, 2100.00);
	
	Pedido pedido1 = new Pedido(1, LocalDate.now(), "CONCLUIDO");
	
	pedido1.adicionarProduto(item1);
	pedido1.adicionarProduto(item2);
	
	
	double total = pedido1.calcularTotalPedido();
	System.out.println("Total do pedido: " + total);
	
	cliente1.realizarPedido(pedido1);
	
	cliente1.listarPedidos();
	
	pedido1.confirmarPedido();
	

	
	
	
	
	

	
	
	
	

	}

}
