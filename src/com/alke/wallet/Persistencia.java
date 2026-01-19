package com.alke.wallet;

import java.io.*;
import java.util.HashMap;

/*
 * La Clase persistencia se ocupa para mantener y guardar los datos y crear un equivalente a una base de datos, 
 * para poder ingresar a la Billetera con un usuario y clave despues de haber cerrado la sesion (mantiene datos guardados)
 */

public class Persistencia {

	/*crea un archivo o base de datos con los datos del usuario para futuros ingresos (usuarios.dat)
	 * ubicado en el directorio raiz del proyecto (incluye nombre de usuario y clave hasheada).
	*/
    private static final String ARCHIVO = "usuarios.dat";

    public static void guardar(HashMap<String, Usuario> usuarios) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            oos.writeObject(usuarios);
        } catch (Exception e) {
            System.out.println("Error al guardar datos");
        }
    }

    @SuppressWarnings("unchecked")
    public static HashMap<String, Usuario> cargar() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO))) {
            return (HashMap<String, Usuario>) ois.readObject();
        } catch (Exception e) {
            return new HashMap<>();
        }
    }
}
