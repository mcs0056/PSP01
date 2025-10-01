package contadorPalabras;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Programa que lee texto desde la entrada estándar y cuenta
 * el número total de palabras. Se considera palabra cualquier
 * secuencia de caracteres separada por espacios
 *
 * Puede usarse de manera independiente o dentro de una tubería (|)
 *
 * Uso:
 *  java contadorPalabras
 *      (escribir texto y finalizar con Ctrl+D en Linux/Mac o Ctrl+Z en Windows)
 *
 * O usando un archivo como entrada:
 *  java contadorPalabras < entrada.txt
 *
 *Salida:
 *  Número total de palabras encontradas en la entrada
 */

public class contadorPalabras {
    public static void main(String[] args) {
        int contador=0;
        try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in))){
            String linea;
            while((linea = br.readLine()) != null){
                String[] palabras = linea.trim().split("\\s+");
                if(!linea.trim().isEmpty()){
                    contador += palabras.length;
                }
            }
            System.out.println("Número total de palabras: " + contador);
        } catch (IOException e) {
            System.err.println("Error al leer de la entrada estándar: " + e.getMessage());
        }
    }
}
