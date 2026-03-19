/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalho.parte.pkg2;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Larissa Wandervegen
 */
public class Bolsa {
    private List<Acao> acoes = new ArrayList<>();
    private List<OrdemCondicional> ordensCondicionais = new ArrayList<>();

    public void adicionarAcao(Acao acao) {
        acoes.add(acao);
    }

    public void adicionarOrdemCondicional(OrdemCondicional oc) {
        ordensCondicionais.add(oc);
    }

    public void verificarOrdensCondicionais() {
        List<OrdemCondicional> executadas = new ArrayList<>();

        for (OrdemCondicional oc : ordensCondicionais) {
            if (oc.deveExecutar()) {
                oc.executar();
                executadas.add(oc);
            }
        }

        ordensCondicionais.removeAll(executadas);
    }
}
