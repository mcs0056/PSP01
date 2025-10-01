package lectorTexto;

import java.io.*;

/**
 * Programa que lee el contenido de un archivo de texto llamado "entrada.txt"
 * y lo muestra línea por línea en la salida estándar.
 *
 * Si el archivo no existe o no se puede leer, se muestra un mensaje de error.
 *
 * Uso:
 *  java lectorTexto
 *
 * Salida:
 *  Contenido del archivo en consola
 */

public class lectorTexto {
    public static void main(String[] args) {
        try (InputStream is = lectorTexto.class.getResourceAsStream("/entrada.txt");
            BufferedReader br = new BufferedReader(new InputStreamReader(is))){

            if(is==null){
                System.err.println("Error: No se pudo encontrar 'entrada.txt' en los recursos.");
                return;
            }

            String linea;
            while((linea = br.readLine()) != null){
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}
