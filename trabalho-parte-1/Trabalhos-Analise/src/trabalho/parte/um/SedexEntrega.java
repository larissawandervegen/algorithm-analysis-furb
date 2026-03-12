/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalho.parte.um;

/**
 *
 * @author Larissa Wandervegen
 */
public class SedexEntrega implements Entrega {

    @Override
    public double calcularFrete(double pesoTotal) {

        double pesoGramas = pesoTotal * 1000;
        if (pesoGramas <= 0) {
            throw new IllegalArgumentException("Sedex não aceita pedidos com peso menor ou igual a 0");
        } else if (pesoGramas <= 500) {
            return 12.50;
        } else if (pesoGramas <= 1000) {
            return 20.00;
        }else {
            double excesso = pesoGramas - 1000;
            double adicional = (excesso / 100) * 1.50;

            return 46.50 + adicional;
        }
    }
}
