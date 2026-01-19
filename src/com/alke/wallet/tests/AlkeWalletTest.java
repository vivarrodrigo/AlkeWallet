package com.alke.wallet.tests;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import com.alke.wallet.*;

/*
 * Luego de correr el test unitario por primera vez, no entregara errores,
 * pero si se vuelve a correr el mismo test, entregara un error,
 * esto se debe a que el test crea usuarios y claves, y gracias a la persistencia
 * estos datos quedan guardados y no deja registrar el mismo nombre y clave mas de una vez,
 * para solucionar esto se debe eliminar el archivo usuarios.dat ubicado en el directorio
 * principal del proyecto AlkeWallet y luego correr el test otra vez.
 */

public class AlkeWalletTest {

    private WalletService service;

    @Before
    public void setUp() {
        service = new WalletService();
    }

    //Valida registro y login de usuario
    @Test
    public void testRegistroYLogin() {
        assertTrue(service.registrar("juan", "1234"));
        assertTrue(service.login("juan", "1234"));
        assertNotNull(service.getUsuarioActivo());
    }

    //testea registro, login de usuario, deposita y revisa saldo
    @Test
    public void testDepositoCLP() {
        service.registrar("ana", "1111");
        service.login("ana", "1111");

        Usuario u = service.getUsuarioActivo();
        u.getCuenta().depositar(5000);

        assertEquals(5000, u.getCuenta().getSaldoCLP(), 0.01);
    }

    //testea registro, login de usuario, deposita, retira y revisa saldo
    @Test
    public void testRetiroCLP() {
        service.registrar("pedro", "2222");
        service.login("pedro", "2222");

        Usuario u = service.getUsuarioActivo();
        u.getCuenta().depositar(3000);
        u.getCuenta().retirar(1000);

        assertEquals(2000, u.getCuenta().getSaldoCLP(), 0.01);
    }

  //testea registro, login de usuario, deposita, convierte moneda y revisa saldo en CLP y USD
    @Test
    public void testConversionParcialUSD() {
        service.registrar("sofia", "3333");
        service.login("sofia", "3333");

        Usuario u = service.getUsuarioActivo();
        u.getCuenta().depositar(9000);
        u.getCuenta().convertirMonto(4500, "USD");

        assertEquals(4500, u.getCuenta().getSaldoCLP(), 0.01);
        assertEquals("USD", u.getCuenta().getMonedaExtranjera());
        assertTrue(u.getCuenta().getSaldoExtranjero() > 0);
    }

    //registra dos usuarios, inicia sesion con uno, deposita y transfiere.
    @Test
    public void testTransferenciaEntreUsuarios() {
        service.registrar("user1", "123");
        service.registrar("user2", "456");

        service.login("user1", "123");
        Usuario origen = service.getUsuarioActivo();
        origen.getCuenta().depositar(5000);

        Usuario destino = service.buscarPorCuenta(
                service.buscarPorCuenta(origen.getNumeroCuenta() + 1).getNumeroCuenta()
        );

        origen.getCuenta().transferir(2000, destino.getCuenta());

        assertEquals(3000, origen.getCuenta().getSaldoCLP(), 0.01);
        assertEquals(2000, destino.getCuenta().getSaldoCLP(), 0.01);
    }

    //Registra usuario, inicia sesion, deposita, retira, convierte y revisa saldo
    @Test
    public void testHistorial() {
        service.registrar("vale", "9999");
        service.login("vale", "9999");

        Usuario u = service.getUsuarioActivo();
        u.getCuenta().depositar(1000);
        u.getCuenta().retirar(200);
        u.getCuenta().convertirMonto(300, "EUR");

        assertEquals(3, u.getCuenta().getHistorial().size());
    }

    //registra e inicia sesion con usuario, testea saldo insuficiente
    @Test(expected = IllegalArgumentException.class)
    public void testRetiroSaldoInsuficiente() {
        service.registrar("diego", "0000");
        service.login("diego", "0000");

        Usuario u = service.getUsuarioActivo();
        u.getCuenta().retirar(100);
    }

    //registra, inicia sesion y cierra sesion
    @Test
    public void testLogout() {
        service.registrar("nico", "abcd");
        service.login("nico", "abcd");
        service.logout();

        assertNull(service.getUsuarioActivo());
    }
}
