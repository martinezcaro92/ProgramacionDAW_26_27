package com.dawarcas.programaciondaw_26_27.UT3.teoria.bloque1;

/**
 * UT3 · Bloque 1 · Mi primer programa en Java
 * Recurso 3 · Comentarios y errores frecuentes
 *
 * QUÉ VAS A APRENDER
 *   - Los tres tipos de comentarios de Java y cuándo usar cada uno.
 *   - Qué es un buen comentario.
 *   - Los tres tipos de errores: de compilación, de ejecución y lógicos.
 *   - Los mensajes de error más frecuentes y qué significan.
 *
 * CÓMO USARLO
 *   Lee los comentarios con calma: en este recurso son el contenido principal.
 *   Las líneas con errores están comentadas para que el programa compile.
 *   Quítales las barras (//) de una en una para ver el error en NetBeans y
 *   vuelve a ponerlas antes de probar la siguiente.
 *
 * @author José Manuel Martínez
 */
public class R3ComentariosYErrores {

    public static void main(String[] args) {

        // =====================================================================
        // PARTE 1 · LOS TRES TIPOS DE COMENTARIOS
        //    Los comentarios son texto para las personas: el compilador los ignora.
        // =====================================================================

        // (a) Comentario de UNA LÍNEA: empieza con dos barras y llega hasta el
        //     final de la línea. También puede ir detrás de una sentencia.
        int horas = 240;   // horas totales del módulo

        /* (b) Comentario de VARIAS LÍNEAS (o de bloque): empieza con barra y
               asterisco y termina con asterisco y barra.
               Todo lo que hay en medio se ignora, aunque ocupe varias líneas. */
        int sesiones = 8;

        /**
         * (c) Comentario de DOCUMENTACIÓN (Javadoc): empieza con barra y dos
         * asteriscos. Se escribe justo encima de una clase o de un método para
         * describirlo. NetBeans lo muestra al pasar el ratón por encima y la
         * herramienta javadoc genera con él páginas web de documentación.
         * Admite etiquetas como la de autor o la de parámetros.
         * Aquí aparece solo como muestra: su sitio es encima de una clase o de
         * un método, como el que hay al principio de este fichero.
         */
        System.out.println("=== Comentarios ===");
        System.out.println("Horas: " + horas + " · Sesiones por semana: " + sesiones);

        // ¿QUÉ ES UN BUEN COMENTARIO? El que explica el PORQUÉ, no lo que ya se ve.
        //   Malo:  suma = suma + nota;   // suma la nota a suma
        //   Bueno: suma = suma + nota;   // se acumula para calcular la media al final
        //
        // COMENTAR CÓDIGO PARA DESACTIVARLO: es útil para probar cosas.
        // En NetBeans selecciona las líneas y pulsa Ctrl + / (Source ▸ Toggle Comment).
        // System.out.println("Esta línea no se ejecuta porque está comentada");
        System.out.println();

        // =====================================================================
        // PARTE 2 · LOS TRES TIPOS DE ERRORES
        // =====================================================================
        //
        // (A) ERRORES DE COMPILACIÓN: el código no respeta las reglas del lenguaje.
        //     NetBeans los subraya en rojo y el programa NO llega a ejecutarse.
        //     Son los más fáciles de arreglar: el mensaje indica la línea exacta.
        //
        // (B) ERRORES DE EJECUCIÓN (excepciones): el programa compila, empieza a
        //     ejecutarse y se detiene de golpe en una línea concreta.
        //
        // (C) ERRORES LÓGICOS: el programa compila y termina sin avisar, pero el
        //     resultado es incorrecto. Son los más difíciles de encontrar: solo se
        //     detectan comprobando los resultados.

        // ---------------------------------------------------------------------
        // (A) ERRORES DE COMPILACIÓN FRECUENTES
        //     Quita las // de una línea para ver el error; después vuelve a ponerlas.
        // ---------------------------------------------------------------------

        // Falta el punto y coma.                         → ';' expected
        // System.out.println("Hola")

        // Falta cerrar las comillas.                     → unclosed string literal
        // System.out.println("Hola);

        // System en minúscula: Java distingue mayúsculas y minúsculas.
        //                                                → package system does not exist
        // system.out.println("Hola");

        // Nombre de método mal escrito.                  → cannot find symbol
        // System.out.printn("Hola");

        // Variable que no existe (o mal escrita: Horas no es horas).
        //                                                → cannot find symbol
        // System.out.println(Horas);

        // Texto entre comillas simples: las simples son para UN carácter.
        //                                                → unclosed character literal
        // System.out.println('Hola');

        // Variable usada sin haberle dado valor.         → variable total might not have been initialized
        // int total;
        // System.out.println(total);

        // Falta una llave de cierre al final del fichero. → reached end of file while parsing

        // La clase pública no se llama igual que el fichero.
        //                                                → class Otra is public, should be declared in a file named Otra.java

        // CONSEJO: arregla siempre el PRIMER error de la lista. A veces un solo
        // fallo (por ejemplo, unas comillas sin cerrar) provoca varios mensajes, y
        // al corregirlo desaparecen todos. También puede pasar lo contrario: el
        // compilador avisa primero de los errores de escritura y, cuando los
        // corriges, aparecen otros nuevos.

        // ---------------------------------------------------------------------
        // (B) ERRORES DE EJECUCIÓN FRECUENTES
        //     Compilan, pero al llegar a esa línea el programa se detiene y muestra
        //     el nombre de la excepción.
        // ---------------------------------------------------------------------

        // Dividir un entero entre 0.         → ArithmeticException: / by zero
        // int cero = 0;
        // System.out.println(10 / cero);

        // Usar una posición que no existe en un array (bloque 3).
        //                                    → ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
        // int[] v = new int[3];
        // System.out.println(v[3]);

        // ---------------------------------------------------------------------
        // (C) UN ERROR LÓGICO
        //     Queremos la media de 6 y 8, que es 7. Este código compila y se
        //     ejecuta sin problemas… pero da 10.
        // ---------------------------------------------------------------------
        System.out.println("=== Error lógico ===");
        double nota1 = 6;
        double nota2 = 8;
        double mediaMal = nota1 + nota2 / 2;     // MAL: primero se divide 8 / 2
        double mediaBien = (nota1 + nota2) / 2;  // BIEN: los paréntesis van primero
        System.out.println("Media mal calculada:  " + mediaMal);    // 10.0
        System.out.println("Media bien calculada: " + mediaBien);   // 7.0
        // Moraleja: comprueba siempre el resultado con un caso que sepas calcular
        // a mano. El compilador no puede saber qué querías hacer.
    }
}

/*
 * PRUEBA TÚ
 *   1. Quita las // de cada línea de la parte (A), de una en una. Copia el
 *      mensaje de error que aparece en la ventana Output y vuelve a comentarla.
 *   2. Escribe un comentario Javadoc encima de esta clase con tu nombre como autor.
 *   3. Muestra el precio con IVA de un producto de 5 € así:
 *      System.out.println(5 + 5 * 21 / 100);
 *      Debería salir 6.05. ¿Qué sale? Es un error lógico: lo entenderás en el
 *      bloque 2 (división entre enteros).
 */
