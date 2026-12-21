package com.dawarcas.programaciondaw_26_27.UT3.teoria.bloque2;

/**
 * UT3 · Bloque 2 · Tipos de datos primitivos
 * Recurso 4 · Constantes con final
 *
 * QUÉ VAS A APRENDER
 *   - Qué es una constante y cómo se declara con final.
 *   - Por qué es mejor usar constantes que «números mágicos».
 *   - Dónde se declaran: dentro del método o en la clase (static final).
 *   - Constantes que ya trae Java: Math.PI, Integer.MAX_VALUE…
 *
 * LA IDEA CLAVE
 *   Una constante es una variable que recibe un valor UNA sola vez y ya no
 *   puede cambiar. Se declara con la palabra final y, por convenio, su nombre
 *   va en MAYÚSCULAS con las palabras separadas por guion bajo: IVA, NOTA_MAXIMA.
 *
 * @author José Manuel Martínez
 */
public class R4Constantes {

    // =========================================================================
    // CONSTANTES DE CLASE: se declaran fuera de los métodos con static final.
    // Se pueden usar en cualquier método de la clase. Es la forma habitual de
    // declarar los valores fijos de un programa. (static lo estudiarás en la UT5.)
    // =========================================================================
    static final double IVA = 0.21;
    static final int NOTA_MAXIMA = 10;
    static final String CENTRO = "IES Ramón Arcas Meca";

    public static void main(String[] args) {

        // =====================================================================
        // 1. CONSTANTE LOCAL: dentro del método, con final
        // =====================================================================
        System.out.println("=== 1. Constantes con final ===");
        final int HORAS_MODULO = 240;
        System.out.println("Horas del módulo: " + HORAS_MODULO);
        // Si quitas las // de la línea siguiente:
        //   cannot assign a value to final variable HORAS_MODULO
        // HORAS_MODULO = 250;

        // Una constante puede declararse sin valor y recibirlo más tarde,
        // pero solo UNA vez. Una segunda asignación da el error:
        //   variable CURSO might already have been assigned
        final int CURSO;
        CURSO = 1;
        // CURSO = 2;
        System.out.println("Curso: " + CURSO);
        System.out.println();

        // =====================================================================
        // 2. ¿POR QUÉ USAR CONSTANTES? Comparación con «números mágicos»
        // =====================================================================
        System.out.println("=== 2. Números mágicos frente a constantes ===");
        double precio = 50.0;

        // SIN constante: ¿qué es 1.21? Si el IVA cambia, hay que buscar y cambiar
        // el número en todos los sitios donde aparezca (y es fácil olvidar alguno).
        double totalMagico = precio * 1.21;

        // CON constante: el código se explica solo y el valor se cambia en un único
        // sitio (la declaración de IVA, arriba del todo).
        double totalConstante = precio * (1 + IVA);

        System.out.printf("Total (número mágico): %.2f €%n", totalMagico);
        System.out.printf("Total (constante IVA): %.2f €%n", totalConstante);
        System.out.println("Nota máxima: " + NOTA_MAXIMA + " · Centro: " + CENTRO);
        System.out.println();

        // =====================================================================
        // 3. CONSTANTES QUE YA TRAE JAVA
        //    Las clases de Java también declaran constantes con static final.
        // =====================================================================
        System.out.println("=== 3. Constantes de Java ===");
        System.out.println("Math.PI = " + Math.PI);
        System.out.println("Math.E = " + Math.E);
        System.out.println("Integer.MAX_VALUE = " + Integer.MAX_VALUE);
        double radio = 3;
        System.out.printf("Área de un círculo de radio 3: %.2f%n", Math.PI * radio * radio);
    }
}

/*
 * PRUEBA TÚ
 *   1. Declara la constante DESCUENTO = 0.15 y calcula el precio final de un
 *      producto de 80 € con descuento y con IVA.
 *   2. Intenta cambiar el valor de IVA dentro del main. Lee el error.
 *   3. Convierte HORAS_MODULO en una constante de clase (static final, junto a
 *      IVA) y comprueba que el programa sigue funcionando.
 */
