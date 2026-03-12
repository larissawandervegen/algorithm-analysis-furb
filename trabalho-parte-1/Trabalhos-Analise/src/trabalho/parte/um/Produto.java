/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabalho.parte.um;

/**
 *
 * @author Larissa Wandervegen
 */
public class Produto {

    private String nome;
    private double valor;
    private double peso;

    public Produto(String nome, double valor, double peso) {
        this.nome = nome;
        this.valor = valor;
        this.peso = peso;
    }

    public double getPeso() {
        return peso;
    }

    public double getValor() {
        return valor;
    }
}
