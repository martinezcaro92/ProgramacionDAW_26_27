package com.dawarcas.programaciondaw_26_27.UT1;

/**
 * UT1 · Introducción a la programación (RA1)
 * Actividad 6 · Acceso al sistema
 *
 * ENUNCIADO
 *   Objetivo: comprobar que una misma solución puede implementarse en distintos
 *   lenguajes de programación. Partiendo de este código en Java, lo ejecutarás,
 *   dibujarás su diagrama de flujo y obtendrás su versión en Python y JavaScript.
 *
 *   Tarea 1. Ejecutar en NetBeans
 *     - Crea la clase «AccesoSistema» en Source Packages y copia el código.
 *     - Ejecútalo con Run File.
 *     - Sustituye el valor de ejemplo por tu nombre.apellido1.
 *   Tarea 2. Lenguajes equivalentes con IA generativa
 *     - Obtén con una IA generativa el código equivalente en Python y JavaScript.
 *     - Ejecuta la versión de Python y comprueba que el resultado es el mismo.
 *
 * QUÉ SE PRACTICA
 *   - El tipo String para guardar textos.
 *   - Cómo se comparan dos textos en Java: con el método equals(), no con ==.
 *
 * SALIDA ESPERADA (con los valores de este fichero)
 *   Acceso denegado
 *
 * @author José Manuel Martínez
 */
public class AccesoSistema {

    public static void main(String[] args) {
        // ENTRADA: la contraseña que "escribe" el usuario.
        String contrasena = "jose.martinez"; // nombre.apellido1 (ejemplo - change)

        // La contraseña correcta que el sistema tiene guardada.
        String password = "password";

        // PROCESO Y SALIDA: equals() compara el contenido de los dos textos,
        // letra a letra. Solo se concede el acceso si son exactamente iguales
        // (también en mayúsculas y minúsculas).
        if (contrasena.equals(password)) {
            System.out.println("Acceso concedido");
        } else {
            System.out.println("Acceso denegado");
        }
    }
}
