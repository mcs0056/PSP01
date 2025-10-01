#PSP01
[GestionDeProcesos1_MiguelCeballosSanchez.pdf](https://github.com/user-attachments/files/22636002/GestionDeProcesos1_MiguelCeballosSanchez.pdf)


📌 1. Aplicación lectorTexto

Descripción: Lee desde un archivo de texto llamado entrada.txt y envía su contenido a la salida estándar, línea por línea.

Comportamiento especial: Si el archivo no existe, muestra un mensaje de error y finaliza el programa.

Ejecución independiente: java -jar lectorTexto.jar

📌 2. Aplicación filtraLineas

Descripción: Recibe texto desde la entrada estándar y muestra únicamente aquellas líneas que tengan más de 20 caracteres.

Salida: Las líneas filtradas se envían a la salida estándar.

Ejecución independiente (ejemplo con entrada manual): java -jar filtraLineas.jar

(escribir líneas por teclado y terminar con Ctrl+D en Linux/Mac o Ctrl+Z en Windows)

📌 3. Aplicación contadorPalabras

Descripción: Recibe texto desde la entrada estándar y cuenta el número total de palabras.

Definición de palabra: cualquier secuencia de caracteres separados por espacios.

Ejecución independiente (ejemplo con entrada manual): java -jar contadorPalabras.jar

🔗 Ejecución combinada con tuberías

Las tres aplicaciones pueden conectarse con tuberías para trabajar en conjunto:

java -jar lectorTexto.jar | java -jar filtraLineas.jar | java -jar contadorPalabras.jar

👉 Flujo del programa:

lectorTexto lee el archivo entrada.txt línea a línea.

Su salida pasa a filtraLineas, que descarta líneas con ≤ 20 caracteres.

Su salida pasa a contadorPalabras, que cuenta el total de palabras resultantes.

📝 Manual de pruebas

Probar cada aplicación por separado:

lectorTexto.jar muestra el contenido del archivo.

filtraLineas.jar recibe líneas y solo deja pasar las que tienen más de 20 caracteres.

contadorPalabras.jar cuenta palabras en el texto recibido.

Probar en cadena con tuberías:

java -jar lectorTexto.jar | java -jar filtraLineas.jar | java -jar contadorPalabras.jar

Resultado esperado: un número entero con el total de palabras filtradas.

Ejemplo de prueba completa:

Contenido de entrada.txt:

Hola Mundo Me llamo Miguel Ceballos Sánchez aaaaaaaaaaaaaaaaa

Ejecución en tubería:

java -jar lectorTexto.jar | java -jar filtraLineas.jar | java -jar contadorPalabras.jar

Salida esperada: 6
