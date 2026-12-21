package com.dawarcas.programaciondaw_26_27.UT3.teoria.bloque3;

import java.util.Arrays;

/**
 * UT3 · Bloque 3 · Arrays
 * Recurso 1 · Arrays unidimensionales: declarar, crear, recorrer y copiar
 *
 * QUÉ VAS A APRENDER
 *   - Qué es un array y sus tres características: tamaño fijo, un único tipo
 *     e índices que empiezan en 0.
 *   - Las distintas formas de declararlo y crearlo.
 *   - Los valores por defecto de sus casillas.
 *   - Tres formas de recorrerlo: for, for invertido y for-each.
 *   - Las operaciones típicas: suma, media, máximo y mínimo.
 *   - Por qué b = a NO copia un array.
 *
 * LA IDEA CLAVE
 *   Un array es una fila de casillas numeradas, todas del mismo tipo:
 *
 *       notas →  | 7 | 5 | 9 | 6 | 8 |
 *       índice     0   1   2   3   4        notas.length = 5
 *
 *   El primer elemento es notas[0] y el último, notas[notas.length - 1].
 *   Una vez creado, su tamaño NO puede cambiar.
 *
 * NOTA: Arrays.toString(array) muestra el contenido de un array en una línea.
 *   Se usa aquí para ver los resultados; la clase Arrays se explica en R2ClaseArrays.
 *
 * @author José Manuel Martínez
 */
public class R1ArraysUnidimensionales {

    public static void main(String[] args) {

        // =====================================================================
        // 1. FORMAS DE DECLARAR Y CREAR UN ARRAY
        // =====================================================================
        System.out.println("=== 1. Declarar y crear ===");

        // (a) Con valores conocidos: inicializador entre llaves.
        //     El tamaño lo decide Java contando los valores.
        int[] notas = {7, 5, 9, 6, 8};

        // (b) Con tamaño, sin valores: new tipo[tamaño]. Las casillas toman el
        //     valor por defecto y se rellenan después.
        double[] precios = new double[3];
        precios[0] = 1.5;
        precios[1] = 2.25;
        precios[2] = 0.8;

        // (c) Declarar primero y crear después (por ejemplo, cuando el tamaño
        //     se conoce más tarde). El tamaño puede venir de una variable.
        int numAlumnos = 4;
        String[] alumnos;
        alumnos = new String[numAlumnos];

        // (d) Volver a asignar valores a un array ya declarado: hay que escribir
        //     new tipo[] delante de las llaves. Sin él:
        //       notas = {1, 2, 3};   → illegal start of expression
        int[] dias = new int[]{1, 2, 3};
        dias = new int[]{10, 20, 30, 40};   // ahora dias es OTRO array, de 4 casillas

        // (e) También se admite int notas2[] = …; (estilo del lenguaje C), pero en
        //     Java se recomienda poner los corchetes junto al tipo: int[] notas2.

        System.out.println("notas   = " + Arrays.toString(notas));
        System.out.println("precios = " + Arrays.toString(precios));
        System.out.println("alumnos = " + Arrays.toString(alumnos));
        System.out.println("dias    = " + Arrays.toString(dias));
        System.out.println();

        // =====================================================================
        // 2. VALORES POR DEFECTO
        //    Al crear un array con new, cada casilla recibe un valor inicial:
        //      números → 0 / 0.0      boolean → false
        //      char → carácter de código 0      objetos (String…) → null (vacío)
        // =====================================================================
        System.out.println("=== 2. Valores por defecto ===");
        System.out.println("int[]     " + Arrays.toString(new int[3]));
        System.out.println("double[]  " + Arrays.toString(new double[3]));
        System.out.println("boolean[] " + Arrays.toString(new boolean[3]));
        System.out.println("String[]  " + Arrays.toString(new String[3]));
        System.out.println();

        // =====================================================================
        // 3. ACCEDER, MODIFICAR Y length
        //    length es un atributo, no un método: se escribe SIN paréntesis.
        //      notas.length()  → cannot find symbol
        // =====================================================================
        System.out.println("=== 3. Acceder y modificar ===");
        System.out.println("Primera nota: " + notas[0]);
        System.out.println("Última nota:  " + notas[notas.length - 1]);
        System.out.println("Tamaño:       " + notas.length);
        notas[1] = 6;                          // modificar una casilla
        notas[2] = notas[2] - 1;               // usar su valor para calcular el nuevo
        alumnos[0] = "Ana";
        alumnos[3] = "Diego";
        System.out.println("notas tras modificar: " + Arrays.toString(notas));
        System.out.println("alumnos: " + Arrays.toString(alumnos));
        // Un índice fuera de 0 … length - 1 detiene el programa:
        // System.out.println(notas[5]);   → ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
        System.out.println();

        // =====================================================================
        // 4. RECORRER UN ARRAY
        // =====================================================================
        System.out.println("=== 4. Recorridos ===");

        // (a) for clásico: tenemos el índice i. Sirve para leer y para MODIFICAR.
        //     La condición es i < length (nunca <=, porque length no es un índice).
        System.out.print("for:            ");
        for (int i = 0; i < notas.length; i++) {
            System.out.print("[" + i + "]=" + notas[i] + " ");
        }
        System.out.println();

        // (b) for invertido: del último índice al primero.
        System.out.print("for invertido:  ");
        for (int i = notas.length - 1; i >= 0; i--) {
            System.out.print(notas[i] + " ");
        }
        System.out.println();

        // (c) for de 2 en 2: solo las posiciones pares.
        System.out.print("posiciones 0, 2, 4: ");
        for (int i = 0; i < notas.length; i += 2) {
            System.out.print(notas[i] + " ");
        }
        System.out.println();

        // (d) for-each: «para cada nota del array». Más corto y sin índices,
        //     pero SOLO sirve para LEER, de principio a fin.
        System.out.print("for-each:       ");
        for (int nota : notas) {
            System.out.print(nota + " ");
        }
        System.out.println();

        // ¡Cuidado! En un for-each, la variable es una COPIA del valor:
        // cambiarla no cambia el array.
        for (int nota : notas) {
            nota = 0;   // solo cambia la copia
        }
        System.out.println("Tras poner nota = 0 en un for-each: " + Arrays.toString(notas));
        System.out.println();

        // =====================================================================
        // 5. OPERACIONES TÍPICAS
        // =====================================================================
        System.out.println("=== 5. Operaciones típicas ===");

        // Suma y media: un acumulador que empieza en 0.
        int suma = 0;
        for (int nota : notas) {
            suma += nota;
        }
        double media = (double) suma / notas.length;   // casting: si no, división entera

        // Máximo y mínimo: empiezan con el PRIMER elemento, nunca con 0.
        int max = notas[0];
        int min = notas[0];
        for (int nota : notas) {
            max = Math.max(max, nota);
            min = Math.min(min, nota);
        }
        System.out.println("Suma: " + suma + " · Media: " + media + " · Máx: " + max + " · Mín: " + min);

        // Rellenar un array con valores calculados (aquí, la tabla del 3).
        int[] tabla3 = new int[10];
        for (int i = 0; i < tabla3.length; i++) {
            tabla3[i] = 3 * (i + 1);
        }
        System.out.println("Tabla del 3: " + Arrays.toString(tabla3));

        // Modificar todos los elementos: subir un punto sin pasar de 10.
        // Se usa el for clásico porque hay que escribir en el array.
        for (int i = 0; i < notas.length; i++) {
            notas[i] = Math.min(notas[i] + 1, 10);
        }
        System.out.println("Notas +1 (máximo 10): " + Arrays.toString(notas));

        // Obtener un array a partir de un texto: split corta por el separador.
        String[] semana = "lunes,martes,miércoles".split(",");
        System.out.println("split: " + Arrays.toString(semana) + " · tamaño " + semana.length);
        System.out.println();

        // =====================================================================
        // 6. ASIGNAR NO ES COPIAR
        //    Una variable de tipo array no guarda las casillas, sino una
        //    REFERENCIA (la dirección donde están). Con b = a, las dos variables
        //    apuntan al MISMO array: si cambias uno, cambia «el otro».
        // =====================================================================
        System.out.println("=== 6. Referencias y copias ===");
        int[] original = {1, 2, 3};
        int[] mismo = original;                                  // NO copia: mismo array
        int[] copia = Arrays.copyOf(original, original.length);  // copia real e independiente
        mismo[0] = 99;
        System.out.println("original: " + Arrays.toString(original));   // [99, 2, 3]
        System.out.println("mismo:    " + Arrays.toString(mismo));      // [99, 2, 3]
        System.out.println("copia:    " + Arrays.toString(copia));      // [1, 2, 3]
        // Por la misma razón, un array final sí se puede modificar por dentro:
        // final impide que la variable apunte a otro array, no que cambien sus casillas.
        final int[] fijo = {1, 2};
        fijo[0] = 5;                 // permitido
        // fijo = new int[3];        → cannot assign a value to final variable fijo
        System.out.println("final int[] modificado: " + Arrays.toString(fijo));
        // Y por eso un array NO se muestra con println(array): saldría la
        // referencia, algo como [I@1b6d3586. Usa Arrays.toString(array).
    }
}

/*
 * PRUEBA TÚ
 *   1. Crea un array con las temperaturas de una semana y muestra la media con
 *      un decimal, la máxima y la mínima.
 *   2. Crea un array de 20 enteros y rellénalo con los números del 20 al 1
 *      (en orden descendente) usando un for.
 *   3. Intenta cambiar las notas a 0 con un for-each y después con un for
 *      clásico. ¿Con cuál funciona? ¿Por qué?
 *   4. Haz int[] b = a; y después b = Arrays.copyOf(a, a.length);. Modifica b
 *      en cada caso y comprueba si a cambia.
 */
