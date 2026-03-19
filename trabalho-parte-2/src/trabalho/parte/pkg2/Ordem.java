/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalho.parte.pkg2;

/**
 *
 * @author Larissa Wandervegen
 */
public class Ordem {
     private String investidorNome;
    private TipoOrdem tipo;
    private double valor;

    public Ordem(String investidorNome, TipoOrdem tipo, double valor) {
        this.investidorNome = investidorNome;
        this.tipo = tipo;
        this.valor = valor;
    }

    public String getInvestidorNome() {
        return investidorNome;
    }

    public TipoOrdem getTipo() {
        return tipo;
    }

    public double getValor() {
        return valor;
    }
}
