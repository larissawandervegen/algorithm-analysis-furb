/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalho.parte.um;

/**
 *
 * @author Larissa Wandervegen
 */
public class PacEntrega implements Entrega {

    @Override
    public double calcularFrete(double pesoTotal) {

        if (pesoTotal <= 0) {
            throw new IllegalArgumentException("PAC não aceita pedidos com peso menor ou igual a 0");
        } else if (pesoTotal <= 1) {
            return 10.0;
        } else if(pesoTotal <= 2) {
            return 15.0;
        } else {
            throw new IllegalArgumentException("PAC não aceita pedidos acima de 2kg");
        }
    }
}