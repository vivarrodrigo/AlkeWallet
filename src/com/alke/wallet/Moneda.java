 package com.alke.wallet;

/*
 * esta clase hace las distintas conversiones entre monedas (CLP, USD y EUR) basandose en el precio actual de las 3 monedas disponibles.
 */
 
public class Moneda {

    public static double obtenerTasa(String origen, String destino) {

        if (origen.equals(destino)) return 1;

        if (origen.equals("CLP") && destino.equals("USD")) return 0.0011;
        if (origen.equals("USD") && destino.equals("CLP")) return 900;

        if (origen.equals("USD") && destino.equals("EUR")) return 0.85;
        if (origen.equals("EUR") && destino.equals("USD")) return 1.18;

        if (origen.equals("CLP") && destino.equals("EUR")) return 0.001;
        if (origen.equals("EUR") && destino.equals("CLP")) return 950;

        throw new IllegalArgumentException("Conversión no válida");
    }
}
