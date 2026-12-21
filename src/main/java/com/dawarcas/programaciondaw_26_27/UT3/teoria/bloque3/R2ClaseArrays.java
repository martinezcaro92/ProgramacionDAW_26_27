package com.dawarcas.programaciondaw_26_27.UT3.teoria.bloque3;

import java.util.Arrays;

/**
 * UT3 · Bloque 3 · Arrays
 * Recurso 2 · Funciones útiles de la clase Arrays
 *
 * QUÉ VAS A APRENDER
 *   Los métodos de la clase java.util.Arrays, que resuelven en una línea
 *   tareas que, si no, necesitarían un bucle:
 *
 *   Arrays.toString(a)            muestra el array: [7, 5, 9]
 *   Arrays.sort(a)                ordena el array de menor a mayor (lo MODIFICA)
 *   Arrays.fill(a, valor)         pone el mismo valor en todas las casillas
 *   Arrays.copyOf(a, n)           copia los n primeros (o amplía con valores por defecto)
 *   Arrays.copyOfRange(a, d, h)   copia desde la posición d hasta h (h no incluida)
 *   Arrays.equals(a, b)           ¿tienen el mismo contenido?
 *   Arrays.binarySearch(a, x)     busca x en un array ORDENADO y devuelve su posición
 *   Arrays.deepToString(m)        muestra una matriz (bloque 3, recurso 3)
 *
 * IMPORTANTE: hay que importar la clase:  import java.util.Arrays;
 *
 * @author José Manuel Martínez
 */
public class R2ClaseArrays {

    public static void main(String[] args) {

        int[] edades = {19, 17, 22, 18, 20};

        // =====================================================================
        // 1. toString: MOSTRAR UN ARRAY
        // =====================================================================
        System.out.println("=== 1. toString ===");
        System.out.println("println(array):       " + edades);   // referencia: [I@…
        System.out.println("Arrays.toString(...): " + Arrays.toString(edades));
        System.out.println();

        // =====================================================================
        // 2. sort: ORDENAR
        //    Ordena de menor a mayor y MODIFICA el array original (no devuelve
        //    nada). Si necesitas conservar el orden original, ordena una copia.
        //    Los String se ordenan alfabéticamente, pero las MAYÚSCULAS van antes
        //    que las minúsculas y las letras con tilde van al final.
        // =====================================================================
        System.out.println("=== 2. sort ===");
        int[] ordenadas = Arrays.copyOf(edades, edades.length);
        Arrays.sort(ordenadas);
        System.out.println("Original:  " + Arrays.toString(edades));
        System.out.println("Ordenadas: " + Arrays.toString(ordenadas));
        // Con el array ordenado, la menor está al principio y la mayor al final:
        System.out.println("Menor: " + ordenadas[0] + " · Mayor: " + ordenadas[ordenadas.length - 1]
                + " · Central: " + ordenadas[ordenadas.length / 2]);
        String[] nombres = {"carla", "Ana", "bruno", "Álvaro", "David"};
        Arrays.sort(nombres);
        System.out.println("Nombres ordenados: " + Arrays.toString(nombres));
        System.out.println();

        // =====================================================================
        // 3. fill: RELLENAR CON UN MISMO VALOR
        // =====================================================================
        System.out.println("=== 3. fill ===");
        int[] puntos = new int[5];
        Arrays.fill(puntos, 10);
        char[] linea = new char[20];
        Arrays.fill(linea, '-');
        System.out.println("puntos: " + Arrays.toString(puntos));
        System.out.println("linea:  " + new String(linea));   // un char[] se convierte en String así
        System.out.println();

        // =====================================================================
        // 4. copyOf y copyOfRange: COPIAR (y «cambiar de tamaño»)
        //    Un array no puede crecer, pero se puede crear una copia más grande.
        // =====================================================================
        System.out.println("=== 4. copyOf y copyOfRange ===");
        int[] primeras3 = Arrays.copyOf(edades, 3);                 // recorta
        int[] ampliado = Arrays.copyOf(edades, 7);                  // amplía con 0
        int[] centro = Arrays.copyOfRange(edades, 1, 4);            // posiciones 1, 2 y 3
        System.out.println("copyOf(edades, 3):          " + Arrays.toString(primeras3));
        System.out.println("copyOf(edades, 7):          " + Arrays.toString(ampliado));
        System.out.println("copyOfRange(edades, 1, 4):  " + Arrays.toString(centro));
        // «Añadir» un elemento al final: copia con una casilla más y rellenarla.
        ampliado = Arrays.copyOf(edades, edades.length + 1);
        ampliado[ampliado.length - 1] = 21;
        System.out.println("Con un elemento más:        " + Arrays.toString(ampliado));
        System.out.println();

        // =====================================================================
        // 5. equals: COMPARAR EL CONTENIDO
        //    == compara las referencias (¿es el mismo array?), no el contenido.
        // =====================================================================
        System.out.println("=== 5. equals ===");
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};
        System.out.println("a == b:             " + (a == b));               // false
        System.out.println("Arrays.equals(a, b): " + Arrays.equals(a, b));   // true
        System.out.println();

        // =====================================================================
        // 6. binarySearch: BUSCAR EN UN ARRAY ORDENADO
        //    Devuelve la posición del elemento. Si no está, devuelve un número
        //    NEGATIVO. ¡Solo funciona bien si el array está ordenado!
        // =====================================================================
        System.out.println("=== 6. binarySearch ===");
        System.out.println("ordenadas = " + Arrays.toString(ordenadas));
        System.out.println("Posición del 20: " + Arrays.binarySearch(ordenadas, 20));   // 3
        System.out.println("Posición del 25: " + Arrays.binarySearch(ordenadas, 25));   // negativo: no está
        System.out.println();

        // =====================================================================
        // 7. OTRAS FORMAS DE COPIAR
        // =====================================================================
        System.out.println("=== 7. clone y System.arraycopy ===");
        int[] clon = edades.clone();                       // copia completa
        int[] destino = new int[8];
        // arraycopy(origen, desdeOrigen, destino, desdeDestino, cuántos)
        System.arraycopy(edades, 0, destino, 2, edades.length);
        System.out.println("clone:     " + Arrays.toString(clon));
        System.out.println("arraycopy: " + Arrays.toString(destino));
        System.out.println();

        // =====================================================================
        // 8. EXTRA: CÁLCULOS EN UNA LÍNEA CON Arrays.stream
        //    Calcula suma, máximo, mínimo y media sin escribir el bucle. Los
        //    «streams» se estudian más adelante; de momento, basta con saber
        //    que existen y comprobar que dan lo mismo que tus bucles.
        // =====================================================================
        System.out.println("=== 8. Extra: Arrays.stream ===");
        System.out.println("Suma:  " + Arrays.stream(edades).sum());
        System.out.println("Máx:   " + Arrays.stream(edades).max().getAsInt());
        System.out.println("Mín:   " + Arrays.stream(edades).min().getAsInt());
        System.out.println("Media: " + Arrays.stream(edades).average().getAsDouble());
        // Y para unir un array de String en un solo texto:
        System.out.println("String.join: " + String.join(" - ", nombres));
    }
}

/*
 * PRUEBA TÚ
 *   1. Ordena {3.5, 1.25, 9.0, 4.75} y muestra el menor y el mayor sin bucles.
 *   2. Crea un array de 7 boolean con fill a true y cambia el último a false.
 *   3. Comprueba que binarySearch da un resultado incorrecto si el array NO
 *      está ordenado (busca el 17 en edades antes de ordenarlo).
 *   4. A partir de {1, 2, 3, 4, 5, 6}, obtén {3, 4, 5} con copyOfRange.
 */
