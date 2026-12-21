package com.dawarcas.programaciondaw_26_27.UT3.teoria.bloque4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * UT3 · Bloque 4 · Enum, List y ArrayList
 * Recurso 3 · Clases envoltorio (wrappers), autoboxing y unboxing
 *
 * QUÉ VAS A APRENDER
 *   - Qué es una clase envoltorio y por qué las listas las necesitan.
 *   - Qué son el autoboxing y el unboxing.
 *   - Los métodos y constantes más útiles de Integer, Double y Character.
 *   - Tres errores típicos: comparar con ==, el valor null y remove en
 *     una List<Integer>.
 *
 * LA IDEA CLAVE
 *   Las colecciones (List, ArrayList, Map…) solo pueden guardar OBJETOS, no
 *   tipos primitivos. Por eso cada tipo primitivo tiene una clase que lo
 *   «envuelve» en un objeto:
 *
 *       byte → Byte      short → Short     int → Integer     long → Long
 *       float → Float    double → Double   char → Character  boolean → Boolean
 *
 *       List<int> notas;        → unexpected type (error de compilación)
 *       List<Integer> notas;    → correcto
 *
 * @author José Manuel Martínez
 */
public class R3Wrappers {

    public static void main(String[] args) {

        // =====================================================================
        // 1. AUTOBOXING Y UNBOXING
        //    Java convierte automáticamente entre el primitivo y su envoltorio:
        //      autoboxing: int → Integer   (al guardar en una lista, por ejemplo)
        //      unboxing:   Integer → int   (al operar o al guardar en un int)
        // =====================================================================
        System.out.println("=== 1. Autoboxing y unboxing ===");
        List<Integer> notas = new ArrayList<>();
        notas.add(7);                  // autoboxing: el int 7 se guarda como Integer
        notas.add(9);
        int primera = notas.get(0);    // unboxing: el Integer se convierte en int
        int suma = notas.get(0) + notas.get(1);   // unboxing al operar
        Integer envuelto = 5;          // autoboxing directo
        int desenvuelto = envuelto;    // unboxing directo
        System.out.println("notas = " + notas + " · primera = " + primera + " · suma = " + suma);
        System.out.println("envuelto = " + envuelto + " · desenvuelto = " + desenvuelto);
        System.out.println();

        // =====================================================================
        // 2. MÉTODOS Y CONSTANTES ÚTILES
        // =====================================================================
        System.out.println("=== 2. Métodos de las clases envoltorio ===");
        // De texto a número (muy usado al leer datos del usuario o de un fichero).
        int edad = Integer.parseInt("19");
        double precio = Double.parseDouble("4.75");
        boolean activo = Boolean.parseBoolean("true");
        System.out.println("parseInt: " + edad + " · parseDouble: " + precio + " · parseBoolean: " + activo);
        // Límites del tipo (recurso R1TiposPrimitivos del bloque 2).
        System.out.println("Integer.MAX_VALUE = " + Integer.MAX_VALUE);
        // Otras utilidades.
        System.out.println("Integer.toBinaryString(10) = " + Integer.toBinaryString(10)); // 1010
        System.out.println("Integer.max(3, 8) = " + Integer.max(3, 8));
        System.out.println("Character.isLetter('ñ') = " + Character.isLetter('ñ'));
        System.out.println("Character.toUpperCase('ñ') = " + Character.toUpperCase('ñ'));
        System.out.println();

        // =====================================================================
        // 3. ERROR TÍPICO 1: COMPARAR Integer CON ==
        //    Un Integer es un objeto: == compara si son el MISMO objeto, no el
        //    valor. Java reutiliza los objetos de -128 a 127, así que con números
        //    pequeños «parece» que funciona… y con números grandes falla.
        //    Para comparar valores de objetos: equals.
        // =====================================================================
        System.out.println("=== 3. Comparar Integer ===");
        Integer a = 127;
        Integer b = 127;
        Integer c = 1000;
        Integer d = 1000;
        System.out.println("127 == 127:        " + (a == b));        // true (objeto reutilizado)
        System.out.println("1000 == 1000:      " + (c == d));        // false ¡objetos distintos!
        System.out.println("1000 equals 1000:  " + c.equals(d));     // true
        System.out.println();

        // =====================================================================
        // 4. ERROR TÍPICO 2: null
        //    Un primitivo siempre tiene valor; un objeto puede valer null (vacío).
        //    En un array de Integer, las casillas empiezan en null, no en 0.
        //    Hacer unboxing de un null detiene el programa:
        //      Integer nada = null;
        //      int n = nada;     → NullPointerException
        // =====================================================================
        System.out.println("=== 4. null ===");
        int[] primitivos = new int[3];
        Integer[] objetos = new Integer[3];
        System.out.println("new int[3]:     " + Arrays.toString(primitivos));   // [0, 0, 0]
        System.out.println("new Integer[3]: " + Arrays.toString(objetos));      // [null, null, null]
        System.out.println();

        // =====================================================================
        // 5. ERROR TÍPICO 3: remove EN UNA List<Integer>
        //    remove(int) borra una POSICIÓN y remove(Object) borra un ELEMENTO.
        //    Con números, remove(1) se interpreta como la posición 1.
        //    Para borrar el VALOR 1 hay que pasarle un Integer.
        // =====================================================================
        System.out.println("=== 5. remove en List<Integer> ===");
        List<Integer> numeros = new ArrayList<>(List.of(5, 1, 8, 1));
        System.out.println("Lista inicial:             " + numeros);
        numeros.remove(1);                       // borra la POSICIÓN 1 (el primer 1)
        System.out.println("remove(1):                 " + numeros);
        numeros.remove(Integer.valueOf(8));      // borra el VALOR 8
        System.out.println("remove(Integer.valueOf(8)): " + numeros);
    }
}

/*
 * PRUEBA TÚ
 *   1. Declara List<int> y lee el error. Corrígelo.
 *   2. Crea List<Double> con 3 precios, súmalos con un for-each que use una
 *      variable double y muestra el total.
 *   3. Comprueba con Integer x = 200, y = 200; qué dan x == y y x.equals(y).
 *   4. En la lista [10, 20, 30], borra el elemento 20 y después la posición 0.
 */
