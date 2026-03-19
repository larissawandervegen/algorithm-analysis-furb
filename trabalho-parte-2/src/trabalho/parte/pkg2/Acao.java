/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalho.parte.pkg2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 *
 * @author Larissa Wandervegen
 */
public class Acao {
    private String nome;
    private double valor;
    private List<Ordem> ordens;
    private List<Investidor> observers;

    public Acao(String nome, double valorInicial) {
        this.nome = nome;
        this.valor = valorInicial;
        this.ordens = new ArrayList<>();
        this.observers = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public double getValor() {
        return valor;
    }

    public void adicionarObserver(Investidor investidor) {
        observers.add(investidor);
    }

    private void notificarObserver() {
        for (Investidor i : observers) {
            i.notificar(nome, valor);
        }
    }

    public void adicionarOrdem(Ordem novaOrdem) {
        Iterator<Ordem> iterator = ordens.iterator();

        while (iterator.hasNext()) {
            Ordem existente = iterator.next();

            if (existente.getTipo() != novaOrdem.getTipo() &&
                existente.getValor() == novaOrdem.getValor()) {

                valor = novaOrdem.getValor();

                iterator.remove();

                notificarObserver();

                return;
            }
        }

        ordens.add(novaOrdem);
    }
}
