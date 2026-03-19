/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalho.parte.pkg2;

/**
 *
 * @author Larissa Wandervegen
 */
public class OrdemCondicional {
    private Investidor investidor;
    private Acao acao;
    private TipoOrdem tipo;
    private double valorOrdem;
    private double valorGatilho;

    public OrdemCondicional(Investidor investidor, Acao acao, TipoOrdem tipo, double valorOrdem, double valorGatilho) {
        this.investidor = investidor;
        this.acao = acao;
        this.tipo = tipo;
        this.valorOrdem = valorOrdem;
        this.valorGatilho = valorGatilho;
    }

    public boolean deveExecutar() {
        return acao.getValor() == valorGatilho;
    }

    public void executar() {
        investidor.registrarOrdem(acao, tipo, valorOrdem);
    }
}
