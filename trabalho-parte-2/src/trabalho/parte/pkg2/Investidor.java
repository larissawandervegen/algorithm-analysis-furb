/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalho.parte.pkg2;

/**
 *
 * @author Larissa Wandervegen
 */
public class Investidor {

    private String nome;

    public Investidor(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void notificar(String acao, double novoValor) {
        System.out.println(nome + " foi notificado: " + acao + " agora vale " + novoValor);
    }
    
    public void registrarOrdem(Acao acao, TipoOrdem tipo, double valor) {
        acao.adicionarOrdem(new Ordem(nome, tipo, valor));
    }

    public void observerAcao(Acao acao) {
        acao.adicionarObserver(this);
    }
}