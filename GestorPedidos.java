package com.dam;

import java.util.logging.Logger;

public class GestorPedidos {

    private static final Logger LOGGER = Logger.getLogger(GestorPedidos.class.getName());

    /**
     * Calcula el precio final pero tiene muy malas prácticas.
     *
     * @param cantidad Cantidad de productos
     * @param p Precio unitario
     * @param t Tipo de cliente (1 = VIP, 2 = Normal, 3 = Nuevo)
     * @return precio final
     */
    public double calcular(int cantidad, double precio, int tipoCliente) {
        double resultado = 0;

        // Validacion basica
        if (cantidad <= 0 || precio <= 0) {
            return -1; // Codigo de error
        }

        // Logica compleja y sucia
        if (cantidad > 50) {
            // Descuento por volumen grande
            resultado = cantidad * precio * 0.90; 
        } else {
            resultado = cantidad * precio;
        }

        switch (tipoCliente) {
        case 1:
        	resultado = resultado - (resultado * 0.05);
        	resultado = resultado + (resultado * 0.10);
        break;
        case 2:
        	resultado = resultado + (resultado * 0.21);
        break;
        case 3:
        	resultado = resultado + 2.5;
        	resultado = resultado + (resultado * 0.21);
        break;
        default:
        System.out.println("Número no reconocido.");
        
        return resultado;
    }
        return resultado;
   }
}