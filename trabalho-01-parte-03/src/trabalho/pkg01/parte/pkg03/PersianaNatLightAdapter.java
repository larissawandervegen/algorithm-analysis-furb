/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalho.pkg01.parte.pkg03;

/**
 *
 * @author David
 */
import br.furb.analise.algoritmos.PersianaNatLight;

public class PersianaNatLightAdapter implements IPersiana {
    private PersianaNatLight persiana; // [cite: 48]

    public PersianaNatLightAdapter(PersianaNatLight persiana) {
        this.persiana = persiana;
    }

    @Override
    public void abrir() {
        if (!persiana.estaPalhetaAberta()) { 
            persiana.abrirPalheta(); 
        }
        try {
            persiana.subirPalheta();
        } catch (Exception e) {
            System.err.println("Erro ao tentar abrir a persiana NatLight: " + e.getMessage());        } 
    }

    @Override
    public void fechar() {
        if (persiana.estaPalhetaErguida()) { 
            persiana.descerPalheta(); 
        }
        try {
            persiana.fecharPalheta();
        } catch (Exception e) {
            System.err.println("Erro ao tentar fechar a persiana NatLight: " + e.getMessage());
        } 
    }
}