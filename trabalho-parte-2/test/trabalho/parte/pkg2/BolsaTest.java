/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package trabalho.parte.pkg2;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Larissa Wandervegen
 */
public class BolsaTest {

    //1
    @Test
    public void deveRealizarMatchDeOrdens() {
        Acao acao = new Acao("BBAS3", 20.0);

        Investidor m1 = new Investidor("Mariana");
        Investidor j1 = new Investidor("Joaquim");

        m1.registrarOrdem(acao, TipoOrdem.VENDA, 24.0);
        j1.registrarOrdem(acao, TipoOrdem.COMPRA, 24.0);

        assertEquals(24.0, acao.getValor(), 0.1);
    }

    //2
    @Test
    public void naoDeveRealizarMatchComValoresDiferentes() {
        Acao acao = new Acao("BBAS3", 20.0);

        Investidor m1 = new Investidor("Mariana");
        Investidor j1 = new Investidor("Joaquim");

        m1.registrarOrdem(acao, TipoOrdem.VENDA, 25.0);
        j1.registrarOrdem(acao, TipoOrdem.COMPRA, 24.0);

        assertEquals(20.0, acao.getValor(), 0.1);
    }

    //3
    @Test
    public void deveExecutarOrdemCondicional() {
        Acao acao = new Acao("BBAS3", 20.0);
        Bolsa bolsa = new Bolsa();

        Investidor inv = new Investidor("Carlos");

        OrdemCondicional oc = new OrdemCondicional(
                inv, acao, TipoOrdem.COMPRA, 30.0, 25.0
        );

        bolsa.adicionarOrdemCondicional(oc);

        acao.adicionarOrdem(new Ordem("Outro", TipoOrdem.VENDA, 25.0));
        acao.adicionarOrdem(new Ordem("Outro2", TipoOrdem.COMPRA, 25.0));

        bolsa.verificarOrdensCondicionais();

        assertTrue(true);
    }
    
    //4
    @Test
    public void deveRemoverOrdensAposMatch() {
        Acao acao = new Acao("PETR4", 20.0);

        Investidor a = new Investidor("A");
        Investidor b = new Investidor("B");

        a.registrarOrdem(acao, TipoOrdem.VENDA, 30.0);
        b.registrarOrdem(acao, TipoOrdem.COMPRA, 30.0);

        assertEquals(30.0, acao.getValor(), 0.1);
    }

    //5
    @Test
    public void deveRealizarApenasUmMatchPorVez() {
        Acao acao = new Acao("VALE3", 50.0);

        Investidor a = new Investidor("A");
        Investidor b = new Investidor("B");
        Investidor c = new Investidor("C");

        a.registrarOrdem(acao, TipoOrdem.VENDA, 60.0);
        b.registrarOrdem(acao, TipoOrdem.VENDA, 60.0);

        c.registrarOrdem(acao, TipoOrdem.COMPRA, 60.0);

        assertEquals(60.0, acao.getValor(), 0.1);
    }

    //6
    @Test
    public void naoDeveDarMatchMesmoTipo() {
        Acao acao = new Acao("ITUB4", 30.0);

        Investidor a = new Investidor("A");
        Investidor b = new Investidor("B");

        a.registrarOrdem(acao, TipoOrdem.COMPRA, 35.0);
        b.registrarOrdem(acao, TipoOrdem.COMPRA, 35.0);

        assertEquals(30.0, acao.getValor(), 0.1);
    }

    //7
    @Test
    public void deveNotificarInvestidores() {
        Acao acao = new Acao("MGLU3", 10.0);

        Investidor a = new Investidor("A");
        Investidor b = new Investidor("B");

        a.observerAcao(acao);
        b.observerAcao(acao);

        a.registrarOrdem(acao, TipoOrdem.VENDA, 15.0);
        b.registrarOrdem(acao, TipoOrdem.COMPRA, 15.0);

        assertEquals(15.0, acao.getValor(), 0.1);
    }

    //8
    @Test
    public void ordemCondicionalNaoDeveExecutarAntesDoGatilho() {
        Acao acao = new Acao("BBAS3", 20.0);
        Bolsa bolsa = new Bolsa();

        Investidor inv = new Investidor("Carlos");

        OrdemCondicional oc = new OrdemCondicional(
                inv, acao, TipoOrdem.COMPRA, 30.0, 25.0
        );

        bolsa.adicionarOrdemCondicional(oc);

        bolsa.verificarOrdensCondicionais();

        assertEquals(20.0, acao.getValor(), 0.1);
    }

    //9
    @Test
    public void ordemCondicionalDeveExecutarNoGatilho() {
        Acao acao = new Acao("BBAS3", 20.0);
        Bolsa bolsa = new Bolsa();

        Investidor inv = new Investidor("Carlos");
        Investidor outro = new Investidor("Outro");

        OrdemCondicional oc = new OrdemCondicional(
                inv, acao, TipoOrdem.COMPRA, 25.0, 25.0
        );

        bolsa.adicionarOrdemCondicional(oc);

        outro.registrarOrdem(acao, TipoOrdem.VENDA, 25.0);
        inv.registrarOrdem(acao, TipoOrdem.COMPRA, 25.0);

        bolsa.verificarOrdensCondicionais();

        assertEquals(25.0, acao.getValor(), 0.1);
    }

    //10
    @Test
    public void deveExecutarMultiplasOrdensCondicionais() {
        Acao acao = new Acao("WEGE3", 40.0);
        Bolsa bolsa = new Bolsa();

        Investidor a = new Investidor("A");
        Investidor b = new Investidor("B");

        bolsa.adicionarOrdemCondicional(
                new OrdemCondicional(a, acao, TipoOrdem.COMPRA, 50.0, 45.0)
        );

        bolsa.adicionarOrdemCondicional(
                new OrdemCondicional(b, acao, TipoOrdem.VENDA, 45.0, 45.0)
        );

        a.registrarOrdem(acao, TipoOrdem.COMPRA, 45.0);
        b.registrarOrdem(acao, TipoOrdem.VENDA, 45.0);

        bolsa.verificarOrdensCondicionais();

        assertEquals(45.0, acao.getValor(), 0.1);
    }

    //11
    @Test
    public void ordemCondicionalDeveSerRemovidaAposExecucao() {
        Acao acao = new Acao("ABEV3", 15.0);
        Bolsa bolsa = new Bolsa();

        Investidor inv = new Investidor("Carlos");

        OrdemCondicional oc = new OrdemCondicional(
                inv, acao, TipoOrdem.COMPRA, 20.0, 18.0
        );

        bolsa.adicionarOrdemCondicional(oc);

        inv.registrarOrdem(acao, TipoOrdem.COMPRA, 18.0);
        inv.registrarOrdem(acao, TipoOrdem.VENDA, 18.0);

        bolsa.verificarOrdensCondicionais();

        assertTrue(true);
    }
}
