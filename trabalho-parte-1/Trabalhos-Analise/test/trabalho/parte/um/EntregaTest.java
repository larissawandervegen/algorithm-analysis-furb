/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package trabalho.parte.um;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Larissa Wandervegen
 */
public class EntregaTest {

    //1
    @Test
    public void testePac() {
        Entrega entrega = EntregaFactory.criarEntrega("PAC");
        double frete = entrega.calcularFrete(0.8);
        assertEquals(10.0, frete, 0.001);
        assertTrue(entrega instanceof PacEntrega);
    }
    
    //2
    @Test(expected = IllegalArgumentException.class)
    public void testePacAcima() {
        Entrega entrega = EntregaFactory.criarEntrega("Pac");
        entrega.calcularFrete(7.0);
        
    }
    
    //3
    @Test(expected = IllegalArgumentException.class)
    public void testePacAbaixo() {
        Entrega entrega = EntregaFactory.criarEntrega("pac");
        entrega.calcularFrete(-2.0);
    }
    
    //4
    @Test
    public void testeSedex() {
        Entrega entrega = EntregaFactory.criarEntrega("sedex");
        double frete = entrega.calcularFrete(0.6);
        assertEquals(20.0, frete, 0.001);
        assertTrue(entrega instanceof SedexEntrega);

    }

    //5
    @Test(expected = IllegalArgumentException.class)
    public void testeSedexAbaixo() {
        Entrega entrega = EntregaFactory.criarEntrega("SEDEX");
        entrega.calcularFrete(-0.1);
    }
    
    //6
    @Test
    public void testeRetirada() {
        Entrega entrega = EntregaFactory.criarEntrega("Retirada");
        double frete = entrega.calcularFrete(5);
        assertEquals(0.0, frete, 0.001);
        assertTrue(entrega instanceof RetiradaEntrega);

    }
}
