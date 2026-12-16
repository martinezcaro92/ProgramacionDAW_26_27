package com.dawarcas.programaciondaw_26_27.UT3.teoria.bloque4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * UT3 · Bloque 4 · Enum, List y ArrayList
 * Recurso 2 · List y ArrayList: diferencias, creación y métodos
 *
 * QUÉ VAS A APRENDER
 *   - Qué diferencia hay entre un array, List y ArrayList.
 *   - Por qué se declara List<String> lista = new ArrayList<>();
 *   - Las formas de crear una lista y cuáles se pueden modificar.
 *   - Los métodos para añadir, consultar, modificar, borrar y ordenar.
 *   - Cómo recorrer una lista y cómo pasar de array a lista y al revés.
 *
 * LIST FRENTE A ArrayList
 *   List es una INTERFAZ: dice QUÉ se puede hacer con una lista (add, get,
 *   remove…). ArrayList es una CLASE que dice CÓMO se hace (por dentro usa un
 *   array que se agranda solo). Hay otras listas, como LinkedList.
 *
 *       List<String> nombres = new ArrayList<>();
 *       └ tipo de la variable   └ objeto que se crea (<> : Java deduce el tipo)
 *
 *   Se declara como List para que el resto del código no dependa del tipo
 *   concreto: si mañana quieres una LinkedList, solo cambias esta línea.
 *
 * ARRAY FRENTE A ArrayList
 *                     array                    ArrayList
 *   Tamaño            fijo                     crece y decrece solo
 *   Tipos             primitivos y objetos     solo objetos (Integer, no int)
 *   Tamaño actual     v.length                 lista.size()
 *   Leer              v[i]                     lista.get(i)
 *   Escribir          v[i] = x                 lista.set(i, x)
 *   Añadir / borrar   no se puede              add(x), remove(i)
 *   Mostrar           Arrays.toString(v)       println(lista)
 *
 * @author José Manuel Martínez
 */
public class R2ListYArrayList {

    public static void main(String[] args) {

        // =====================================================================
        // 1. FORMAS DE CREAR UNA LISTA
        // =====================================================================
        System.out.println("=== 1. Crear listas ===");

        // (a) Vacía y modificable. La forma más habitual.
        List<String> compra = new ArrayList<>();

        // (b) Inmutable, con valores fijos: List.of. NO admite add, remove ni set.
        //     compra.add en una List.of → UnsupportedOperationException
        List<String> dias = List.of("lunes", "martes", "miércoles");

        // (c) Modificable con valores iniciales: copia de una List.of.
        List<Integer> notas = new ArrayList<>(List.of(7, 5, 9, 6));

        // (d) Arrays.asList: tamaño FIJO. Admite set, pero no add ni remove.
        List<String> colores = Arrays.asList("rojo", "verde", "azul");
        colores.set(0, "negro");    // permitido
        // colores.add("blanco");   → UnsupportedOperationException

        System.out.println("compra  = " + compra + " · ¿vacía? " + compra.isEmpty());
        System.out.println("dias    = " + dias);
        System.out.println("notas   = " + notas);
        System.out.println("colores = " + colores);
        System.out.println();

        // =====================================================================
        // 2. AÑADIR ELEMENTOS
        // =====================================================================
        System.out.println("=== 2. Añadir ===");
        compra.add("pan");                      // al final
        compra.add("leche");
        compra.add("arroz");
        compra.add(1, "huevos");                // en la posición 1: desplaza el resto
        compra.addFirst("café");                // al principio (Java 21)
        compra.addLast("sal");                  // al final (Java 21)
        compra.addAll(List.of("aceite", "pan")); // todos los de otra lista (se admiten repetidos)
        System.out.println(compra);
        System.out.println();

        // =====================================================================
        // 3. CONSULTAR
        // =====================================================================
        System.out.println("=== 3. Consultar ===");
        System.out.println("size():            " + compra.size());
        System.out.println("get(2):            " + compra.get(2));
        System.out.println("getFirst():        " + compra.getFirst());     // Java 21
        System.out.println("getLast():         " + compra.getLast());      // Java 21
        System.out.println("contains(\"sal\"):   " + compra.contains("sal"));
        System.out.println("indexOf(\"pan\"):    " + compra.indexOf("pan"));      // primera aparición
        System.out.println("lastIndexOf(\"pan\"): " + compra.lastIndexOf("pan")); // última aparición
        System.out.println("indexOf(\"kiwi\"):   " + compra.indexOf("kiwi"));     // -1: no está
        System.out.println("frequency(\"pan\"):  " + Collections.frequency(compra, "pan")); // cuántas veces
        // compra.get(20);  → IndexOutOfBoundsException: Index 20 out of bounds for length 8
        System.out.println();

        // =====================================================================
        // 4. MODIFICAR Y BORRAR
        //    remove(int) borra una POSICIÓN · remove(objeto) borra ese ELEMENTO
        //    (la primera vez que aparece). Con List<Integer> hay que tener cuidado:
        //    lo verás en el recurso R3Wrappers.
        // =====================================================================
        System.out.println("=== 4. Modificar y borrar ===");
        compra.set(0, "té");                   // sustituye la posición 0
        System.out.println("set(0, \"té\"):        " + compra);
        compra.remove("pan");                  // por valor: el primer "pan"
        System.out.println("remove(\"pan\"):       " + compra);
        compra.remove(0);                      // por posición
        System.out.println("remove(0):           " + compra);
        compra.removeLast();                   // el último (Java 21); también removeFirst()
        System.out.println("removeLast():        " + compra);
        System.out.println();

        // =====================================================================
        // 5. ORDENAR, INVERTIR, MÁXIMO Y MÍNIMO
        // =====================================================================
        System.out.println("=== 5. Ordenar ===");
        System.out.println("notas:                " + notas);
        System.out.println("reversed() (copia):   " + notas.reversed());   // no modifica la lista
        System.out.println("max / min:            " + Collections.max(notas) + " / " + Collections.min(notas));
        Collections.sort(notas);               // de menor a mayor (modifica la lista)
        System.out.println("Collections.sort:     " + notas);
        Collections.reverse(notas);            // invierte la lista (la modifica)
        System.out.println("Collections.reverse:  " + notas);
        System.out.println();

        // =====================================================================
        // 6. RECORRER UNA LISTA
        // =====================================================================
        System.out.println("=== 6. Recorrer ===");

        // (a) for con índice: cuando se necesita la posición.
        for (int i = 0; i < compra.size(); i++) {
            System.out.println((i + 1) + ". " + compra.get(i));
        }

        // (b) for-each: cuando solo se leen los elementos.
        int suma = 0;
        for (int nota : notas) {        // cada Integer se convierte en int solo
            suma += nota;
        }
        System.out.printf("Media de las notas: %.2f%n", (double) suma / notas.size());

        // ¡CUIDADO! No se puede añadir ni borrar elementos de una lista mientras
        // se recorre con for-each:  → ConcurrentModificationException
        // for (String p : compra) { compra.remove(p); }
        System.out.println();

        // =====================================================================
        // 7. DE ARRAY A LISTA Y DE LISTA A ARRAY
        // =====================================================================
        System.out.println("=== 7. Conversiones ===");
        String[] vectorNombres = {"Ana", "Luis", "Eva"};
        List<String> listaNombres = new ArrayList<>(Arrays.asList(vectorNombres)); // array → lista modificable
        listaNombres.add("Juan");
        String[] deVuelta = listaNombres.toArray(new String[0]);                   // lista → array
        System.out.println("Lista: " + listaNombres + " · Array: " + Arrays.toString(deVuelta));
        // Con un array de primitivos (int[]) no funciona Arrays.asList: hay que
        // recorrerlo y añadir los elementos uno a uno (como en el ejercicio 4.4).

        // Y para vaciar la lista:
        listaNombres.clear();
        System.out.println("Tras clear(): " + listaNombres + " · size = " + listaNombres.size());
    }
}

/*
 * PRUEBA TÚ
 *   1. Crea una lista con 5 ciudades, inserta "Lorca" en la posición 2, borra la
 *      última y muestra la lista ordenada alfabéticamente.
 *   2. Intenta añadir un elemento a la lista dias (creada con List.of). Lee la
 *      excepción y corrígelo creando una copia modificable.
 *   3. Con Collections.frequency, cuenta cuántas veces aparece el 6 en
 *      List.of(6, 7, 6, 5, 6).
 *   4. Recorre una lista de precios con for-each y calcula el total con IVA.
 */
