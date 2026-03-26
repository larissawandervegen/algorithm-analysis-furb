/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalho.pkg01.parte.pkg03;

/**
 *
 * @author David
 */
import java.util.ArrayList;
import java.util.List;

public class CasaInteligente {
    private List<ILampada> lampadas = new ArrayList<>();
    private List<IArCondicionado> aresCondicionados = new ArrayList<>();
    private List<IPersiana> persianas = new ArrayList<>();

    public void adicionarLampada(ILampada l) { lampadas.add(l); }
    public void adicionarArCondicionado(IArCondicionado a) { aresCondicionados.add(a); }
    public void adicionarPersiana(IPersiana p) { persianas.add(p); }

    public void ativarModoSono() {
        for (ILampada l : lampadas) l.desligar();
        for (IArCondicionado a : aresCondicionados) a.desligar();
        for (IPersiana p : persianas) p.fechar();
    }

    public void ativarModoTrabalho() {
        for (ILampada l : lampadas) l.ligar();
        for (IArCondicionado a : aresCondicionados) {
            a.ligar();
            a.definirTemperatura(25);
        }
        for (IPersiana p : persianas) p.abrir();
    }
}