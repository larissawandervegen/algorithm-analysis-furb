/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalho.parte.um;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Larissa Wandervegen
 */

public class Pedido {

    private List<Produto> produtos = new ArrayList<>();

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public double getPesoTotal() {
        double peso = 0;
        for (Produto p : produtos) {
            peso += p.getPeso();
        }
        return peso;
    }
}
