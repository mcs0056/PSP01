package filtraLineas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Programa que lee texto desde la entrada estándar y muestra solo
 * aquellas líneas que tengan más de 20 caracteres
 *
 * Puede usarse de manera independiente o en una tubería (|)
 *
 * Uso:
 *  java filtraLineas
 *      (Escribir texto y finalizar con Ctrl+D en Linux/Mac o Ctrl+Z en Windows)
 *
 *O usando redirección desde un archivo:
 *  java filtraLineas < entrada.txt
 *
 *Salida:
 *  Solo las líneas que tengan más de 20 caracteres
 */

public class filtraLineas {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))){
            String linea;
            while((linea = br.readLine()) != null){
                if(linea.length() > 20) {
                    System.out.println(linea);
                }
            }
        }catch (IOException e){
            System.err.println("Error al leer de la entrada estándar: " + e.getMessage());
        }
    }
}
