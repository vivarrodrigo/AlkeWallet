package com.alke.wallet;

import java.util.HashMap;

/*
 * La clase WalletService maneja y valida el inicio de sesion y persistencia de datos
 */

public class WalletService {

    private HashMap<String, Usuario> usuarios;
    private Usuario usuarioActivo;

    public WalletService() {
        usuarios = Persistencia.cargar();
    }

    public boolean registrar(String nombre, String password) {
        if (usuarios.containsKey(nombre)) return false;
        usuarios.put(nombre, new Usuario(nombre, password));
        Persistencia.guardar(usuarios);
        return true;
    }

    public boolean login(String nombre, String password) {
        Usuario u = usuarios.get(nombre);
        if (u != null && u.validarPassword(password)) {
            usuarioActivo = u;
            return true;
        }
        return false;
    }

    public void logout() {
        usuarioActivo = null;
    }

    public Usuario getUsuarioActivo() {
        return usuarioActivo;
    }

    public Usuario buscarPorCuenta(int numeroCuenta) {
        return usuarios.values().stream()
                .filter(u -> u.getNumeroCuenta() == numeroCuenta)
                .findFirst()
                .orElse(null);
    }
}
