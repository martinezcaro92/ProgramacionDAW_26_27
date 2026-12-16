package com.dawarcas.programaciondaw_26_27.UT4.teoria.bloque2;

/**
 * UT4 · Bloque 2 · Estructuras repetitivas
 * Recurso 5 · Patrones con bucles: contadores, acumuladores, banderas,
 *             máximos, break y continue. ¿Qué bucle elijo?
 *
 * QUÉ VAS A APRENDER
 *   Las «recetas» que aparecen una y otra vez dentro de los bucles. Si las
 *   reconoces, la mayoría de los ejercicios se reducen a combinarlas.
 *
 *   CONTADOR      cuenta cuántas veces pasa algo      empieza en 0 · c++
 *   ACUMULADOR    va sumando (o multiplicando)        empieza en 0 (o en 1) · s += x
 *   BANDERA       recuerda si algo ha pasado          boolean que empieza en false
 *   MÁX / MÍN     el mayor o el menor visto           empieza con el PRIMER valor
 *   break         sale del bucle en ese momento
 *   continue      salta al principio de la vuelta siguiente
 *
 * @author José Manuel Martínez
 */
public class R5PatronesConBucles {

    public static void main(String[] args) {

        int[] notas = {7, 3, 9, 5, 4, 10, 6};

        // =====================================================================
        // 1. CONTADOR Y ACUMULADOR
        //    Contador: se suma 1 cada vez que se cumple algo.
        //    Acumulador: se suma el valor en cada vuelta.
        //    Los dos se declaran e inicializan ANTES del bucle (si se declaran
        //    dentro, vuelven a 0 en cada vuelta).
        // =====================================================================
        System.out.println("=== 1. Contador y acumulador ===");
        int aprobados = 0;          // contador
        int suma = 0;               // acumulador
        for (int nota : notas) {
            suma += nota;
            if (nota >= 5) {
                aprobados++;        // contador CONDICIONAL: solo cuando se cumple
            }
        }
        System.out.println("Aprobados: " + aprobados + " de " + notas.length);
        System.out.printf("Media: %.2f%n", (double) suma / notas.length);
        System.out.println();

        // =====================================================================
        // 2. MÁXIMO Y MÍNIMO CON SU POSICIÓN
        //    Empiezan con el PRIMER elemento (no con 0: si todas las notas
        //    fueran negativas, o si buscas el mínimo, 0 daría un resultado falso).
        // =====================================================================
        System.out.println("=== 2. Máximo y mínimo ===");
        int max = notas[0];
        int posMax = 0;
        int min = notas[0];
        for (int i = 1; i < notas.length; i++) {   // desde 1: el 0 ya está contado
            if (notas[i] > max) {
                max = notas[i];
                posMax = i;
            }
            if (notas[i] < min) {
                min = notas[i];
            }
        }
        System.out.println("Máxima: " + max + " (posición " + posMax + ") · Mínima: " + min);
        System.out.println();

        // =====================================================================
        // 3. BANDERA + break: BUSCAR
        //    La bandera empieza en false («todavía no lo he encontrado») y cambia
        //    a true al encontrarlo. break sale del bucle: no hace falta seguir.
        //    Después del bucle, la bandera dice qué ha pasado.
        // =====================================================================
        System.out.println("=== 3. Bandera y break ===");
        int buscado = 10;
        boolean encontrado = false;
        int posicion = -1;
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] == buscado) {
                encontrado = true;
                posicion = i;
                break;              // sale del for: el resto no se revisa
            }
        }
        if (encontrado) {
            System.out.println("El " + buscado + " está en la posición " + posicion);
        } else {
            System.out.println("El " + buscado + " no está");
        }

        // Bandera que empieza en true: «¿están TODOS aprobados?»
        // Basta con UN suspenso para que pase a false.
        boolean todosAprobados = true;
        for (int nota : notas) {
            if (nota < 5) {
                todosAprobados = false;
                break;
            }
        }
        System.out.println("¿Todos aprobados? " + todosAprobados);
        System.out.println();

        // =====================================================================
        // 4. continue: SALTAR UNA VUELTA
        //    continue no sale del bucle: abandona la vuelta actual y pasa a la
        //    siguiente. Útil para ignorar los datos que no interesan.
        // =====================================================================
        System.out.println("=== 4. continue ===");
        System.out.print("Notas aprobadas: ");
        for (int nota : notas) {
            if (nota < 5) {
                continue;           // los suspensos se saltan
            }
            System.out.print(nota + " ");
        }
        System.out.println();
        System.out.println();

        // =====================================================================
        // 5. break EN BUCLES ANIDADOS
        //    break solo sale del bucle en el que está (el más interno).
        //    Aquí el for interno podría dar 10 vueltas, pero el break lo corta:
        //    en la fila f se dibujan solo f + 1 asteriscos.
        // =====================================================================
        System.out.println("=== 5. break en bucles anidados ===");
        for (int fila = 1; fila <= 3; fila++) {
            for (int col = 1; col <= 10; col++) {
                if (col > fila + 1) {
                    break;          // sale del for interno; el externo sigue
                }
                System.out.print("* ");
            }
            System.out.println("← fila " + fila);
        }
        System.out.println();

        // =====================================================================
        // ¿QUÉ BUCLE ELIJO?
        //   ¿Sé cuántas vueltas habrá (o recorro posiciones)?        → for
        //   ¿Solo leo todos los elementos de un array o lista?       → for-each
        //   ¿Repito mientras pase algo, quizá ninguna vez?           → while
        //   ¿Tiene que hacerse al menos una vez (menú, validar)?     → do-while
        //   Cualquier bucle puede escribirse con while, pero elegir el adecuado
        //   hace que el código se entienda a la primera.
        //
        // DEPURAR UN BUCLE EN NETBEANS
        //   Si el resultado no cuadra, en lugar de llenar el código de println:
        //   1. Haz clic en el número de línea para poner un punto de ruptura.
        //   2. Ejecuta con Debug File (Ctrl + Mayús + F5).
        //   3. Avanza línea a línea con F8 y mira los valores en la ventana Variables.
        // =====================================================================
    }
}

/*
 * PRUEBA TÚ
 *   1. Cuenta cuántas notas hay de cada tipo: suspensos, aprobados (5-6),
 *      notables (7-8) y sobresalientes (9-10).
 *   2. Busca la PRIMERA nota suspensa y su posición. Si no hay, indícalo.
 *   3. Calcula la media SIN contar la nota más alta ni la más baja.
 *   4. Muestra los números del 1 al 50 saltando los múltiplos de 7 (continue)
 *      y parando al llegar al primer múltiplo de 13 (break).
 */
