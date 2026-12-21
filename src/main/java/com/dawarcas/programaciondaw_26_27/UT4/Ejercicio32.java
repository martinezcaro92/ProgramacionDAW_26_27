package com.dawarcas.programaciondaw_26_27.UT4;

import java.util.Scanner;

/**
 * UT4 · Programación estructurada en Java (RA3)
 * Bloque 3 · Funciones propias de Java (la API)
 * Ejercicio 3.2 · Letra del DNI (Medio · 15 min)
 *
 * ENUNCIADO
 *   - Lee el número del DNI como String con nextLine().
 *   - Valida que tenga 8 caracteres y que todos sean dígitos (Character.isDigit).
 *   - Conviértelo a int con Integer.parseInt.
 *   - La letra es la de la posición numero % 23 en "TRWAGMYFPDXBNJZSQVHLCKE".
 *   - Prueba: 12345678 → 12345678Z
 *   Pista: charAt(posicion) devuelve el carácter de esa posición.
 *
 * QUÉ SE PRACTICA
 *   - Métodos de String: strip(), length(), charAt().
 *   - Character.isDigit para comprobar cada carácter.
 *   - Integer.parseInt para pasar de texto a número.
 *   - Una BANDERA (valido) que se apaga en cuanto aparece un carácter incorrecto.
 *
 * ¿POR QUÉ SE LEE COMO TEXTO Y NO CON nextInt()?
 *   - Con nextInt() se perderían los ceros iniciales: 01234567 se guardaría
 *     como 1234567 (7 cifras).
 *   - Si el usuario escribe letras, nextInt() detiene el programa. Leyendo un
 *     texto, primero se valida y solo después se convierte.
 *
 * ERRORES TÍPICOS
 *   - Llamar a parseInt antes de validar: un texto con letras lanza
 *     NumberFormatException.
 *   - Equivocarse al copiar la cadena de letras.
 *
 * AMPLIACIÓN
 *   Validar un DNI completo con letra (por ejemplo «12345678Z»), aceptando la
 *   letra en minúscula.
 *
 * EJEMPLO DE EJECUCIÓN
 *   Número de DNI (8 dígitos): 12345678
 *   DNI completo: 12345678Z
 *
 * @author José Manuel Martínez
 */
public class Ejercicio32 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Tabla oficial de letras: la posición 0 es la T, la 1 la R…
        final String LETRAS = "TRWAGMYFPDXBNJZSQVHLCKE";

        // Apartado 1: se lee como texto; strip() quita los espacios de los extremos.
        System.out.print("Número de DNI (8 dígitos): ");
        String texto = sc.nextLine().strip();

        // Apartado 2: validación.
        // La bandera empieza con el resultado de comprobar la longitud…
        boolean valido = texto.length() == 8;
        // …y se revisa carácter a carácter. La condición «&& valido» hace que el
        // bucle termine en cuanto se encuentra un carácter que no es un dígito.
        for (int i = 0; i < texto.length() && valido; i++) {
            if (!Character.isDigit(texto.charAt(i))) {
                valido = false;
            }
        }

        if (!valido) {
            System.out.println("Formato incorrecto: deben ser 8 dígitos");
        } else {
            // Apartado 3: ahora sí es seguro convertir el texto en número.
            int numero = Integer.parseInt(texto);
            // Apartado 4: el resto de dividir entre 23 (de 0 a 22) es la
            // posición de la letra en la cadena.
            char letra = LETRAS.charAt(numero % 23);
            System.out.println("DNI completo: " + texto + letra);
        }
    }
}
