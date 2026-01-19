package com.alke.wallet;

import java.io.Serializable;

/*
 * en la clase Usuario se almacenan los datos del usuario (nombre, clave, numero de cuenta y cuenta)
 */

public class Usuario implements Serializable {

    private static int contadorCuentas = 1000; // Asigna numeros de cuenta automaticamente

    private String nombre;
    private String password; // /Clave almacenada (hash)
    private int numeroCuenta;
    private Cuenta cuenta;

    // Constructor con el hash de clave
    public Usuario(String nombre, String password) {
        this.nombre = nombre;
        this.password = PasswordUtils.hashPassword(password); // Hash de clave
        this.numeroCuenta = contadorCuentas++; // Numero unico de cuenta
        this.cuenta = new Cuenta(); // Inicializa la cuenta
    }

    // Metodo para validar la clave ingresada por usuario
    public boolean validarPassword(String password) {
        return this.password.equals(PasswordUtils.hashPassword(password));
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public Cuenta getCuenta() {
        return cuenta;
    }
}
