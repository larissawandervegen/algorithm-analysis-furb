/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalho.parte.um;

/**
 *
 * @author Larissa Wandervegen
 */
public class Main {

    public static void main(String[] args) {

        Pedido pedido = new Pedido();

        pedido.adicionarProduto(new Produto("Livro Java", 50, 0.4));
        pedido.adicionarProduto(new Produto("Livro Algoritmos", 70, 0.8));

        double pesoTotal = pedido.getPesoTotal();

        Entrega entrega = EntregaFactory.criarEntrega("sedex");

        double frete = entrega.calcularFrete(pesoTotal);

        System.out.println("Peso total: " + pesoTotal + " kg");
        System.out.println("Frete: R$ " + frete);
    }
}