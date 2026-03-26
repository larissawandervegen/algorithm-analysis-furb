/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalho.pkg01.parte.pkg03;

/**
 *
 * @author David
 */
import br.furb.analise.algoritmos.ArCondicionadoVentoBaumn;

public class ArCondicionadoVentoBaumnAdapter implements IArCondicionado {
    private ArCondicionadoVentoBaumn ar;

    public ArCondicionadoVentoBaumnAdapter(ArCondicionadoVentoBaumn ar) {
        this.ar = ar;
    }

    @Override
    public void ligar() { ar.ligar(); } // [cite: 64]

    @Override
    public void desligar() { ar.desligar(); } // [cite: 70]

    @Override
    public void aumentarTemperatura() {
        ar.definirTemperatura(ar.getTemperatura() + 1); // [cite: 72, 76]
    }

    @Override
    public void diminuirTemperatura() {
        ar.definirTemperatura(ar.getTemperatura() - 1); // [cite: 72, 76]
    }

    @Override
    public void definirTemperatura(int temperatura) {
        ar.definirTemperatura(temperatura); // [cite: 72]
    }
}

