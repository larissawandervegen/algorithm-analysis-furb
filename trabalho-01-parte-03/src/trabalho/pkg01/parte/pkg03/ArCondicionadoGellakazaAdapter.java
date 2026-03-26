/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabalho.pkg01.parte.pkg03;

import br.furb.analise.algoritmos.ArCondicionadoGellaKaza;

public class ArCondicionadoGellakazaAdapter implements IArCondicionado {
    private ArCondicionadoGellaKaza ar; 

    public ArCondicionadoGellakazaAdapter(ArCondicionadoGellaKaza ar) {
        this.ar = ar;
    }

    @Override
    public void ligar() { ar.ativar(); } 

    @Override
    public void desligar() { ar.desativar(); } 
    @Override
    public void aumentarTemperatura() { ar.aumentarTemperatura(); } 
    @Override
    public void diminuirTemperatura() { ar.diminuirTemperatura(); } 

    @Override
    public void definirTemperatura(int temperatura) {
        while (ar.getTemperatura() < temperatura) { ar.aumentarTemperatura(); }
        while (ar.getTemperatura() > temperatura) { ar.diminuirTemperatura(); }
    }
}