package com.dawarcas.programaciondaw_26_27.UT4;

import java.util.Scanner;

/**
 * UT4 · Programación estructurada en Java (RA3)
 * Bloque 3 · Funciones propias de Java (la API)
 * Ejercicio 3.4 · Validador de contraseñas (Medio · 20 min)
 *
 * ENUNCIADO
 *   - Lee una contraseña y comprueba 5 criterios recorriéndola carácter a
 *     carácter: 8 caracteres o más · una mayúscula · una minúscula · un
 *     dígito · un carácter especial.
 *   - Usa Character.isUpperCase, isLowerCase, isDigit e isWhitespace.
 *   - Muestra [OK] o [--] en cada criterio.
 *   - Nivel con un switch: 5 → FUERTE · 3-4 → MEDIA · resto → DÉBIL.
 *   Pista: usa una bandera boolean por criterio y ponla a true cuando
 *   encuentres el carácter.
 *
 * QUÉ SE PRACTICA
 *   - Los métodos de Character para clasificar un carácter.
 *   - Varias BANDERAS: cada una empieza en false y pasa a true en cuanto
 *     aparece un carácter de su tipo.
 *   - El operador ternario para elegir entre [OK] y [--].
 *   - Un switch con varios case agrupados (3 y 4).
 *
 * ¿QUÉ ES UN CARÁCTER «ESPECIAL»?
 *   Cualquiera que no sea mayúscula, minúscula, dígito ni espacio: ! @ # $ …
 *   Por eso se comprueba en el último else if: solo se llega a él si no es
 *   ninguna de las otras cosas.
 *
 * ERRORES TÍPICOS
 *   - Usar if sueltos en lugar de else if: un mismo carácter podría contar en
 *     varias categorías (aquí no pasa, pero hay que entender por qué).
 *   - Considerar especial el espacio en blanco.
 *   - Comprobar la longitud dentro del bucle: basta con hacerlo una vez.
 *
 * AMPLIACIÓN
 *   Generar una contraseña aleatoria segura de 12 caracteres con Random.
 *
 * EJEMPLO DE EJECUCIÓN
 *   Contraseña: Daw2026!
 *   [OK] Al menos 8 caracteres
 *   [OK] Una mayúscula
 *   [OK] Una minúscula
 *   [OK] Un dígito
 *   [OK] Un carácter especial
 *   Seguridad: FUERTE (5/5)
 *
 * @author José Manuel Martínez
 */
public class Ejercicio34 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Contraseña: ");
        String pass = sc.nextLine();

        // Una bandera por criterio: al principio no se ha encontrado nada.
        boolean mayuscula = false, minuscula = false, digito = false, especial = false;

        // Se recorre la contraseña carácter a carácter.
        for (int i = 0; i < pass.length(); i++) {
            char c = pass.charAt(i);
            if (Character.isUpperCase(c)) {
                mayuscula = true;
            } else if (Character.isLowerCase(c)) {
                minuscula = true;
            } else if (Character.isDigit(c)) {
                digito = true;
            } else if (!Character.isWhitespace(c)) {
                // No es letra, ni dígito, ni espacio: es un carácter especial.
                especial = true;
            }
        }

        // La longitud no depende de cada carácter: se comprueba fuera del bucle.
        boolean longitud = pass.length() >= 8;

        // Ternario: si la bandera es true, [OK]; si no, [--].
        System.out.println((longitud ? "[OK] " : "[--] ") + "Al menos 8 caracteres");
        System.out.println((mayuscula ? "[OK] " : "[--] ") + "Una mayúscula");
        System.out.println((minuscula ? "[OK] " : "[--] ") + "Una minúscula");
        System.out.println((digito ? "[OK] " : "[--] ") + "Un dígito");
        System.out.println((especial ? "[OK] " : "[--] ") + "Un carácter especial");

        // Contador: cuántos criterios se cumplen (de 0 a 5).
        int cumplidos = 0;
        if (longitud) {
            cumplidos++;
        }
        if (mayuscula) {
            cumplidos++;
        }
        if (minuscula) {
            cumplidos++;
        }
        if (digito) {
            cumplidos++;
        }
        if (especial) {
            cumplidos++;
        }

        // Nivel de seguridad con un switch: 3 y 4 comparten el mismo código.
        String nivel;
        switch (cumplidos) {
            case 5:
                nivel = "FUERTE";
                break;
            case 3:
            case 4:
                nivel = "MEDIA";
                break;
            default:            // 0, 1 o 2
                nivel = "DÉBIL";
                break;
        }
        System.out.println("Seguridad: " + nivel + " (" + cumplidos + "/5)");

        if (pass.contains(" ")) {
            System.out.println("Aviso: no se recomienda usar espacios");
        }
    }
}
