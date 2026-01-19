package com.alke.wallet;

import java.io.Serializable;
import java.time.LocalDateTime;

/*
 * La clase transaccion es para guardar todo tipo de transacciones y entregar los datos
 * cuando son pedidos a traves de la opcion "Ver Historial" en el menu de usuario,
 * muestra una descripcion, monto, moneda, hora y fecha de cada transaccion.
 */

public class Transaccion implements Serializable {

    private String descripcion;
    private Object monto;
    private String moneda;
    private LocalDateTime fecha;

    public Transaccion(String descripcion, Object monto, String moneda) {
        this.descripcion = descripcion;
        this.monto = monto;
        this.moneda = moneda;
        this.fecha = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return descripcion + " | " + monto + " " + moneda + " " + " | " + fecha + " | ";
    }
}
