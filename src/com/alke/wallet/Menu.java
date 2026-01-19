package com.alke.wallet;

import java.util.Scanner;

/*
 * Como su nombre lo indica esta clase es el Menu, que es donde interactua y puede iniciar acciones el usuario, 
 * como crear cuenta, iniciar sesion, depositar, retirar, convertir monedas, transferir, etc.).
 */

public class Menu {

    private WalletService service;
    private Scanner sc;

    public Menu() {
        service = new WalletService();
        sc = new Scanner(System.in);
    }

    public void iniciar() {

        int opcion;
        do {
        	System.out.println("*************************************");//Esta es la seccion de Bienvenida
            System.out.println("*           Alke Wallet             *");
            System.out.println("*           Bienvenido!             *");
            System.out.println("*************************************");
            System.out.println("1. Registrarse");
            System.out.println("2. Iniciar sesión");
            System.out.println("3. Salir");
            System.out.println("-------------------------------------");//aqui los usuarios pueden registrarse, iniciar sesion o salir
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> registrar();
                case 2 -> login();
                case 3 -> System.out.println("\n" + "Gracias por usar Alke Wallet!");
                default -> System.out.println("Seleccione una opcion valida");
            }
        } while (opcion != 3);
    }

    private void registrar() {
    	
    	System.out.println("-------------------------------------");//seccion registro
    	System.out.println("");
        System.out.print("Usuario: ");
        String nombre = sc.next();
        System.out.print("Contraseña: ");
        String pass = sc.next();

        if (service.registrar(nombre, pass)) {
        	System.out.println("");
            System.out.println("✅ Usuario registrado correctamente");
            System.out.println("");
        } else {
        	System.out.println("");
            System.out.println("❌ El usuario ya existe");
            System.out.println("");
        }
    }

    private void login() {
    	System.out.println("-------------------------------------");//seccion de login
    	System.out.println("");
        System.out.print("Usuario: ");
        String nombre = sc.next();
        System.out.print("Contraseña: ");
        String pass = sc.next();

        if (service.login(nombre, pass)) {
        	System.out.println("");
            System.out.println("✅ Inicio de sesión exitoso");
            System.out.println("");
            menuUsuario();
        } else {
        	System.out.println("");
            System.out.println("❌ Credenciales incorrectas");
            System.out.println("");
        }
    }

    private void menuUsuario() {

        Usuario u = service.getUsuarioActivo();
        int op;

        do {
        	System.out.println("*************************************");//seccion de menu de usuario registrado
            System.out.println("*           Alke Wallet             *");
            System.out.println("*************************************");
            System.out.println("            MENÚ USUARIO             ");
            System.out.println("-------------------------------------");
            System.out.println("|         Cuenta Nº: " + u.getNumeroCuenta()+"           |");
            System.out.println("-------------------------------------");
            System.out.println("1. Depositar CLP");
            System.out.println("2. Retirar CLP");
            System.out.println("3. Transferir");
            System.out.println("4. Convertir monto a USD/EUR");
            System.out.println("5. Ver saldos");
            System.out.println("6. Ver historial");
            System.out.println("7. Cerrar sesión");
            System.out.println("-------------------------------------");
            System.out.print("Seleccione una opción: ");

            op = sc.nextInt();

            try {
                switch (op) {

                    case 1 -> {
                    	System.out.println("-------------------------------------");//Depositos
                        System.out.print("Ingrese monto a depositar: ");
                        double monto = sc.nextDouble();
                        u.getCuenta().depositar(monto);
                        System.out.println("");
                        System.out.println("✅ Depósito realizado correctamente!");
                        System.out.println("");
                        System.out.println("Saldo CLP: " + u.getCuenta().getSaldoCLP());
                        System.out.println("");
                    }

                    case 2 -> {
                    	System.out.println("-------------------------------------");//Retiros
                        System.out.print("Ingrese monto a retirar: ");
                        double monto = sc.nextDouble();
                        u.getCuenta().retirar(monto);
                        System.out.println("");
                        System.out.println("✅ Retiro realizado correctamente!");
                        System.out.println("");
                        System.out.println("Saldo CLP: " + u.getCuenta().getSaldoCLP());
                        System.out.println("");
                    }

                    case 3 -> {
                    	System.out.println("-------------------------------------");//Transferencias
                        System.out.print("Ingrese número de cuenta destino: ");
                        int cuentaDestino = sc.nextInt();
                        System.out.println("");
                        System.out.print("Ingrese monto a transferir: ");
                        double monto = sc.nextDouble();

                        Usuario destino = service.buscarPorCuenta(cuentaDestino);

                        if (destino == null) {
                        	System.out.println("");
                            System.out.println("❌ Cuenta destino no encontrada");
                            System.out.println("");
                            System.out.println("Saldo CLP: " + u.getCuenta().getSaldoCLP());
                            System.out.println("");
                        } else {
                            u.getCuenta().transferir(monto, destino.getCuenta());
                            System.out.println("");
                            System.out.println("✅ Transferencia realizada con éxito!");
                            System.out.println("");
                            System.out.println("Saldo CLP: " + u.getCuenta().getSaldoCLP());
                            System.out.println("");
                        }
                    }

                    case 4 -> {
                    	System.out.println("-------------------------------------");//Conversion de moneda
                        System.out.print("Ingrese monto CLP a convertir: ");
                        double monto = sc.nextDouble();
                        System.out.print("Ingrese moneda destino (USD/EUR): ");
                        String moneda = sc.next().toUpperCase();

                        u.getCuenta().convertirMonto(monto, moneda);
                        System.out.println("");
                        System.out.println("✅ Conversión realizada correctamente!");
                    }

                    case 5 -> {
                    	System.out.println("-------------------------------------");//Saldo
                    	System.out.println("");
                        System.out.println("💰 Saldo CLP: " + u.getCuenta().getSaldoCLP());

                        if (u.getCuenta().getMonedaExtranjera() != null) {
                            System.out.println("💱 Saldo "
                                    + u.getCuenta().getMonedaExtranjera()
                                    + ": " + u.getCuenta().getSaldoExtranjero());
                            System.out.println("");
                        } else {
                        	System.out.println("");
                            System.out.println("💱 No posee saldo en moneda extranjera");
                            System.out.println("");
                        }
                    }

                    case 6 -> {
                    	System.out.println("-------------------------------------");//Historial
                    	System.out.println("");
                        System.out.println("📜 HISTORIAL DE TRANSACCIONES");
                        System.out.println("");
                        if (u.getCuenta().getHistorial().isEmpty()) {
                            System.out.println("No hay transacciones registradas");
                            System.out.println("");
                        } else {
                            u.getCuenta().getHistorial().forEach(System.out::println);
                            System.out.println("");
                        }
                    }

                    case 7 -> {
                    	System.out.println("-------------------------------------");//Cierre de sesion
                        service.logout();
                        System.out.println("");
                        System.out.println("🔒 Sesión cerrada correctamente");
                        System.out.println("");
                    }

                    default -> System.out.println("❌ Opción inválida");
                }

            } catch (Exception e) {
                System.out.println("❌ Error: " + e.getMessage());
            }

        } while (op != 7);
    }
}
