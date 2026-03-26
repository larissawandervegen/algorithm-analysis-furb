/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalho.pkg01.parte.pkg03;

/**
 *
 * @author David
 */
import br.furb.analise.algoritmos.LampadaShoyuMi;

public class LampadaShoyuMiAdapter implements ILampada {
    private LampadaShoyuMi lampada; // [cite: 43]

    public LampadaShoyuMiAdapter(LampadaShoyuMi lampada) {
        this.lampada = lampada;
    }

    @Override
    public void ligar() { lampada.ligar(); } // [cite: 45]

    @Override
    public void desligar() { lampada.desligar(); } // [cite: 46]
}

