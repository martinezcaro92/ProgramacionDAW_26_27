package com.dawarcas.programaciondaw_26_27.UT4.teoria.bloque2;

/**
 * UT4 · Bloque 2 · Estructuras repetitivas
 * Recurso 3 · El bucle for
 *
 * QUÉ VAS A APRENDER
 *   - Las tres partes del for y en qué orden se ejecutan.
 *   - Variantes: contar hacia arriba, hacia abajo, de n en n, con dos variables.
 *   - Cálculos clásicos: sumas, factorial y tablas.
 *   - Bucles anidados: un for dentro de otro.
 *   - Dónde «existe» la variable del for y los errores más frecuentes.
 *
 * LA IDEA CLAVE
 *   El for se usa cuando SE SABE cuántas vueltas habrá. Reúne en una línea
 *   las tres piezas que en un while van separadas:
 *
 *       for (inicialización; condición; actualización) {
 *           sentencias;
 *       }
 *
 *       for (int i = 1; i <= 5; i++) { … }      ←→     int i = 1;
 *             ①         ②       ④                     while (i <= 5) {
 *                                                         …          ③
 *                                                         i++;
 *                                                     }
 *
 *   Orden: ① una sola vez al principio · ② se comprueba · ③ cuerpo ·
 *          ④ actualización · vuelta a ② … hasta que ② sea false.
 *   Equivale al Para i <- 1 Hasta 5 Con Paso 1 de PSeInt.
 *
 * @author José Manuel Martínez
 */
public class R3For {

    public static void main(String[] args) {

        // =====================================================================
        // 1. VARIANTES DEL for
        // =====================================================================
        System.out.println("=== 1. Variantes ===");

        System.out.print("De 1 a 5:          ");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.print("De 0 a 4 (i < 5):  ");     // 5 vueltas, típico con arrays
        for (int i = 0; i < 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.print("De 10 a 1:         ");
        for (int i = 10; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.print("De 0 a 20, de 5 en 5: ");
        for (int i = 0; i <= 20; i += 5) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.print("Dos variables:     ");    // una sube y otra baja
        for (int i = 1, j = 10; i < j; i++, j--) {
            System.out.print("(" + i + "," + j + ") ");
        }
        System.out.println();
        System.out.println();

        // =====================================================================
        // 2. CÁLCULOS CLÁSICOS
        // =====================================================================
        System.out.println("=== 2. Cálculos clásicos ===");

        // Suma de 1 a 100 (acumulador).
        int suma = 0;
        for (int i = 1; i <= 100; i++) {
            suma += i;
        }
        System.out.println("1 + 2 + … + 100 = " + suma);

        // Factorial: 10! = 1 × 2 × … × 10. El acumulador de un producto
        // empieza en 1 (con 0, todo daría 0). Se usa long: crece muy deprisa.
        long factorial = 1;
        for (int i = 1; i <= 10; i++) {
            factorial *= i;
        }
        System.out.println("10! = " + factorial);

        // Tabla de multiplicar con columnas alineadas.
        int tabla = 7;
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%2d x %2d = %3d%n", tabla, i, tabla * i);
        }
        System.out.println();

        // =====================================================================
        // 3. BUCLES ANIDADOS
        //    Por cada vuelta del bucle EXTERNO, el INTERNO da TODAS sus vueltas.
        //    Si el externo da 3 vueltas y el interno 4, el cuerpo interno se
        //    ejecuta 3 × 4 = 12 veces. Patrón típico: externo = filas,
        //    interno = columnas, y println al terminar cada fila.
        // =====================================================================
        System.out.println("=== 3. Bucles anidados ===");

        // Rectángulo de 3 filas y 6 columnas.
        for (int fila = 1; fila <= 3; fila++) {
            for (int col = 1; col <= 6; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();

        // Triángulo: el interno depende del externo (la fila f tiene f asteriscos).
        int altura = 5;
        for (int f = 1; f <= altura; f++) {
            for (int c = 1; c <= f; c++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();

        // Pirámide centrada: en la fila f, (altura - f) espacios y (2f - 1) asteriscos.
        for (int f = 1; f <= altura; f++) {
            for (int e = 1; e <= altura - f; e++) {
                System.out.print(" ");
            }
            for (int c = 1; c <= 2 * f - 1; c++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();

        // =====================================================================
        // 4. ÁMBITO: LA VARIABLE DEL for SOLO EXISTE DENTRO DEL for
        //    for (int i = 0; i < 3; i++) { … }
        //    System.out.println(i);     → cannot find symbol
        //    Si se necesita después, se declara ANTES del bucle:
        // =====================================================================
        System.out.println("=== 4. Ámbito de la variable ===");
        int k;
        for (k = 0; k < 3; k++) {
            // cuerpo vacío a propósito
        }
        System.out.println("Al terminar el for, k vale " + k);
        System.out.println();

        // =====================================================================
        // 5. ERRORES FRECUENTES
        //    (a) Una vuelta de más o de menos («off by one»): con i <= 10 desde 0
        //        hay 11 vueltas, no 10. Cuenta siempre: de 0 con <, de 1 con <=.
        //    (b) Punto y coma detrás del for. Compila, pero el bucle da sus vueltas
        //        sin hacer nada y el bloque de llaves se ejecuta UNA vez:
        //          for (int i = 0; i < 5; i++); { System.out.println("Hola"); }
        //    (c) Modificar la variable del for dentro del cuerpo (i = …): hace el
        //        bucle difícil de seguir y puede volverlo infinito.
        //    (d) Actualizar en sentido contrario: for (int i = 0; i < 10; i--)
        //        → i se aleja de 10: bucle infinito (hasta que desborda).
        // =====================================================================
        System.out.println("=== 5. Off by one ===");
        int vueltas = 0;
        for (int i = 0; i <= 10; i++) {
            vueltas++;
        }
        System.out.println("for (int i = 0; i <= 10; i++) da " + vueltas + " vueltas");
    }
}

/*
 * PRUEBA TÚ
 *   1. Muestra los múltiplos de 3 entre 3 y 30 de dos formas: con i += 3 y con
 *      i++ y una multiplicación.
 *   2. Calcula la suma de los números pares entre 1 y 50.
 *   3. Muestra las tablas del 1 al 10 completas con dos for anidados.
 *   4. Dibuja un triángulo invertido de altura 5 (5 asteriscos en la primera fila).
 */
