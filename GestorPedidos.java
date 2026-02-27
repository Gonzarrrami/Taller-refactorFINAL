package com.dam;

public class GestorPedidos {

    /**
     * Este es ahora tu método principal (orquestador).
     * Llama a los otros dos para obtener el resultado final.
     */
    public double calcular(int cantidad, double precio, int tipoCliente) {
        double subtotal = subtotal(cantidad, precio);
        return descuentoCliente(tipoCliente, subtotal);
    }

    // MÉTODO 1: Independiente
    public double subtotal(int cantidad, double precio) {
        // 1. Valida que el precio y la cantidad sean números positivos
        if (cantidad <= 0 || precio <= 0) {
            return -1;
        }

        // 2. Calcula el descuento por volumen
        if (cantidad > 50) {
            return cantidad * precio * 0.90;
        } else {
            return cantidad * precio;
        }
    }

    // MÉTODO 2: Calcula el descuento dependiendo del tipo de cliente
    public double descuentoCliente(int tipoCliente, double subtotal) {
        if (subtotal == -1) return -1; 

        double resultado = subtotal;

        switch (tipoCliente) {
            case 1:
                resultado = resultado * 0.95;
                resultado = resultado * 1.10;
                break;
            case 2:
                resultado = resultado * 1.21;
                break;
            case 3:
                resultado = (resultado + 2.5) * 1.21;
                break;
            default:
                System.out.println("Número no reconocido.");
                break;
        }
        
        return resultado;
    }
}