package com.dawarcas.programaciondaw_26_27.UT4.teoria.bloque2;

/**
 * UT4 · Bloque 2 · Estructuras repetitivas
 * Recurso 1 · El bucle while
 *
 * QUÉ VAS A APRENDER
 *   - Cómo funciona un while y sus tres piezas: inicializar, comprobar y actualizar.
 *   - Cómo hacer una traza (seguir el valor de las variables vuelta a vuelta).
 *   - Cuándo se usa: cuando NO se sabe de antemano cuántas vueltas habrá.
 *   - Por qué un while puede no ejecutarse nunca.
 *   - Cómo se produce un bucle infinito y cómo evitarlo.
 *
 * LA IDEA CLAVE
 *   while repite un bloque MIENTRAS la condición sea verdadera. Comprueba la
 *   condición ANTES de cada vuelta. Equivale al Mientras … Hacer de PSeInt.
 *
 *       inicialización;                 int i = 1;
 *       while (condición) {             while (i <= 3) {
 *           sentencias;                     System.out.println(i);
 *           actualización;                  i++;
 *       }                               }
 *
 *              ┌──────────────┐
 *        ┌───→ │ ¿condición?  │── false ──→ sigue después del bucle
 *        │     └──────────────┘
 *        │            │ true
 *        │     ┌──────────────┐
 *        └──── │    cuerpo    │
 *              └──────────────┘
 *
 * @author José Manuel Martínez
 */
public class R1While {

    public static void main(String[] args) {

        // =====================================================================
        // 1. UN while SENCILLO Y SU TRAZA
        //
        //   vuelta │ i antes │ ¿i <= 3? │ muestra │ i después
        //   ───────┼─────────┼──────────┼─────────┼──────────
        //     1    │    1    │   true   │    1    │    2
        //     2    │    2    │   true   │    2    │    3
        //     3    │    3    │   true   │    3    │    4
        //     -    │    4    │   false  │    -    │  (sale)
        //
        //   La condición se comprueba 4 veces y el cuerpo se ejecuta 3.
        // =====================================================================
        System.out.println("=== 1. Contar de 1 a 3 ===");
        int i = 1;                  // 1. inicialización
        while (i <= 3) {            // 2. condición
            System.out.println("Vuelta " + i);
            i++;                    // 3. actualización: acerca el bucle a su fin
        }
        System.out.println("Al salir, i vale " + i);
        System.out.println();

        // =====================================================================
        // 2. CUENTA ATRÁS
        // =====================================================================
        System.out.println("=== 2. Cuenta atrás ===");
        int segundos = 5;
        while (segundos > 0) {
            System.out.print(segundos + "... ");
            segundos--;
        }
        System.out.println("¡Despegue!");
        System.out.println();

        // =====================================================================
        // 3. CUANDO NO SE SABE CUÁNTAS VUELTAS HABRÁ
        //    Es el uso típico del while: se repite hasta alcanzar un objetivo.
        //    ¿Cuántos años tarda en duplicarse un ahorro al 5 % anual?
        // =====================================================================
        System.out.println("=== 3. ¿Cuántos años para duplicar 1000 €? ===");
        double ahorro = 1000;
        final double INTERES = 0.05;
        int anios = 0;                      // contador de vueltas
        while (ahorro < 2000) {
            ahorro = ahorro * (1 + INTERES);
            anios++;
        }
        System.out.printf("Años: %d · Ahorro final: %.2f €%n", anios, ahorro);
        System.out.println();

        // =====================================================================
        // 4. RECORRER LAS CIFRAS DE UN NÚMERO
        //    n % 10 da la última cifra y n / 10 la quita. Se repite mientras
        //    queden cifras (n > 0). Cuántas vueltas: depende del número.
        // =====================================================================
        System.out.println("=== 4. Cifras de un número ===");
        int numero = 40527;
        int n = numero;                     // copia: así no se pierde el original
        int cifras = 0;
        int sumaCifras = 0;
        int alReves = 0;
        while (n > 0) {
            int ultima = n % 10;            // 7, 2, 5, 0, 4
            sumaCifras += ultima;
            alReves = alReves * 10 + ultima;
            cifras++;
            n = n / 10;                     // 4052, 405, 40, 4, 0
        }
        System.out.println(numero + " tiene " + cifras + " cifras, que suman " + sumaCifras
                + ". Al revés: " + alReves);
        System.out.println();

        // =====================================================================
        // 5. VALOR CENTINELA: repetir hasta encontrar un valor especial
        //    Se procesan notas hasta encontrar un -1, que indica «fin de datos».
        //    (Aquí las notas vienen de un array; en un programa real se leerían
        //    con Scanner. El patrón es el mismo.)
        // =====================================================================
        System.out.println("=== 5. Centinela ===");
        int[] lecturas = {7, 5, 9, 6, -1, 8};   // el 8 no se procesa: va después del -1
        int pos = 0;
        int suma = 0;
        while (lecturas[pos] != -1) {
            suma += lecturas[pos];
            pos++;
        }
        System.out.println("Notas procesadas: " + pos + " · Suma: " + suma);
        System.out.println();

        // =====================================================================
        // 6. UN while PUEDE NO EJECUTARSE NUNCA
        //    Si la condición es false desde el principio, el cuerpo se salta.
        //    Esta es la gran diferencia con el do-while (recurso R2DoWhile).
        // =====================================================================
        System.out.println("=== 6. Cero vueltas ===");
        int stock = 0;
        while (stock > 0) {
            System.out.println("Vendiendo una unidad…");   // nunca se ejecuta
            stock--;
        }
        System.out.println("No había stock: el bucle no ha dado ninguna vuelta");
        System.out.println();

        // =====================================================================
        // 7. BUCLES INFINITOS: LOS ERRORES MÁS FRECUENTES
        //    Si la condición nunca llega a ser false, el programa no termina.
        //    En NetBeans se detiene con el botón cuadrado rojo de la ventana Output.
        //
        //    (a) Olvidar la actualización:
        //          int k = 1;
        //          while (k <= 3) { System.out.println(k); }   // k siempre vale 1
        //
        //    (b) Actualizar en sentido contrario:
        //          while (k <= 3) { k--; }                     // k se aleja de 3
        //
        //    (c) Punto y coma detrás del while. ¡Compila sin avisar!
        //          while (k <= 3); { k++; }
        //        El ; es el cuerpo (vacío) del bucle, que se repite sin fin; el
        //        bloque de llaves queda fuera y nunca se llega a él.
        //
        //    (d) Una condición que no puede cumplirse con los valores que toma:
        //          while (x != 10) { x += 3; }    // con x = 0: 0, 3, 6, 9, 12… nunca 10
        // =====================================================================
    }
}

/*
 * PRUEBA TÚ
 *   1. Haz la traza del apartado 2 en una tabla. ¿Cuánto vale segundos al salir?
 *   2. Calcula cuántos años tarda en triplicarse el ahorro al 3 %.
 *   3. Comprueba si un número es capicúa comparándolo con su versión al revés.
 *   4. Escribe un while que muestre las potencias de 2 menores que 1000.
 */
