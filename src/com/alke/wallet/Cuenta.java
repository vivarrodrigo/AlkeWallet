package com.alke.wallet;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/*
 * Esta clase contiene los detalles de la cuenta bancaria (CLP = Peso Chileno, USD=Dolar EEUU y EUR = Euros)  
 */

public class Cuenta implements Serializable {

    private double saldoCLP;
    private double saldoExtranjero;
    private String monedaExtranjera; // Dolares o Euros
    private List<Transaccion> historial;

    public Cuenta() {
        this.saldoCLP = 0;
        this.saldoExtranjero = 0;
        this.monedaExtranjera = null;
        this.historial = new ArrayList<>();
    }

    public double getSaldoCLP() {
        return saldoCLP;
    }

    public double getSaldoExtranjero() {
        return saldoExtranjero;
    }

    public String getMonedaExtranjera() {
        return monedaExtranjera;
    }

    public List<Transaccion> getHistorial() {
        return historial;
    }

    public void depositar(double monto) {
        if (monto <= 0) throw new IllegalArgumentException("Monto inválido");
        saldoCLP += monto;
        historial.add(new Transaccion("DEPÓSITO", monto, "CLP"));
    }

    public void retirar(double monto) {
        if (monto <= 0 || monto > saldoCLP)
            throw new IllegalArgumentException("Saldo insuficiente");
        saldoCLP -= monto;
        historial.add(new Transaccion("RETIRO", monto, "CLP"));
    }

    public void convertirMonto(double monto, String monedaDestino) {

        if (monto <= 0 || monto > saldoCLP)
            throw new IllegalArgumentException("Monto inválido");

        if (!monedaDestino.equals("USD") && !monedaDestino.equals("EUR"))
            throw new IllegalArgumentException("Moneda no válida");

        double tasa = Moneda.obtenerTasa("CLP", monedaDestino);
        double convertido = monto * tasa;

        saldoCLP -= monto;
        saldoExtranjero += convertido;
        monedaExtranjera = monedaDestino;

        historial.add(new Transaccion(
                "CONVERSIÓN",
                monto + " CLP → " + convertido + " " + monedaDestino,
                monedaDestino
        ));
    }

    public void transferir(double monto, Cuenta destino) {

        if (monto <= 0 || monto > saldoCLP)
            throw new IllegalArgumentException("Saldo insuficiente");

        saldoCLP -= monto;
        destino.saldoCLP += monto;

        historial.add(new Transaccion("TRANSFERENCIA ENVIADA", monto, "CLP"));
        destino.historial.add(new Transaccion("TRANSFERENCIA RECIBIDA", monto, "CLP"));
    }
}
