/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalho.parte.um;

/**
 *
 * @author Larissa Wandervegen
 */
public class EntregaFactory {

    public static Entrega criarEntrega(String tipo) {

        switch (tipo.toLowerCase()) {
            case "pac":
                return new PacEntrega();

            case "sedex":
                return new SedexEntrega();

            case "retirada":
                return new RetiradaEntrega();

            default:
                throw new RuntimeException("Tipo de entrega inválido");
        }
    }
}
