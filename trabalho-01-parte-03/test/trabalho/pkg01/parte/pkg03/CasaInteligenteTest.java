package trabalho.pkg01.parte.pkg03;



import br.furb.analise.algoritmos.ArCondicionadoGellaKaza;
import br.furb.analise.algoritmos.LampadaPhellipes;
import br.furb.analise.algoritmos.PersianaNatLight;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class CasaInteligenteTest {

    private CasaInteligente casa;
    
    private LampadaPhellipes lampPhellipes;
    private ArCondicionadoGellaKaza arGellakaza;
    private PersianaNatLight persianaNat;

    @Before
    public void setUp() {
        casa = new CasaInteligente();
        
        lampPhellipes = new LampadaPhellipes(); 
        arGellakaza = new ArCondicionadoGellaKaza(); 
        persianaNat = new PersianaNatLight();

        casa.adicionarLampada(new LampadaPhellipesAdapter(lampPhellipes));
        casa.adicionarArCondicionado(new ArCondicionadoGellakazaAdapter(arGellakaza));
        casa.adicionarPersiana(new PersianaNatLightAdapter(persianaNat));
    }

    @Test
    public void testModoSono() {
        casa.ativarModoSono();

        // luzes são desligadas 
        assertEquals(0, lampPhellipes.getIntensidade()); 
        
        // ar-condicionado é desligado 
        assertFalse(arGellakaza.estaLigado()); 
        
        // persiana fechada 
        assertFalse(persianaNat.estaPalhetaAberta()); 
    }

    @Test
    public void testModoTrabalho() {
        casa.ativarModoTrabalho();

        // luzes ligadas 
        assertEquals(100, lampPhellipes.getIntensidade());
        
        // ar-condicionado ligado e em 25 graus 
        assertTrue(arGellakaza.estaLigado());
        assertEquals(25, arGellakaza.getTemperatura());
        
        // persianas abertas 
        assertTrue(persianaNat.estaPalhetaAberta()); 
        assertTrue(persianaNat.estaPalhetaErguida());
    }
    
    @Test
    public void testGellakazaDefinirTemperaturaLoop() {
        ArCondicionadoGellakazaAdapter adapter = new ArCondicionadoGellakazaAdapter(arGellakaza);
        assertEquals(28, arGellakaza.getTemperatura());
        
        adapter.definirTemperatura(20);
        assertEquals(20, arGellakaza.getTemperatura());
    }
}