/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalho.pkg01.parte.pkg03;

/**
 *
 * @author David
 */
import br.furb.analise.algoritmos.LampadaPhellipes;

public class LampadaPhellipesAdapter implements ILampada {
    private LampadaPhellipes lampada; 
    public LampadaPhellipesAdapter(LampadaPhellipes lampada) {
        this.lampada = lampada;
    }

    @Override
    public void ligar() { lampada.setIntensidade(100); } 

    @Override
    public void desligar() { lampada.setIntensidade(0); } 
}