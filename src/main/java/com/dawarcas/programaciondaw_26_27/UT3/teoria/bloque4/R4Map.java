package com.dawarcas.programaciondaw_26_27.UT3.teoria.bloque4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * UT3 · Bloque 4 · Enum, List y ArrayList
 * Recurso 4 · Extra: Map, colecciones de pares clave → valor
 *
 * QUÉ VAS A APRENDER
 *   - Qué es un Map y en qué se diferencia de una lista.
 *   - Las tres implementaciones más usadas y en qué orden guardan los datos.
 *   - Los métodos para añadir, consultar, modificar y borrar.
 *   - Cómo recorrer un Map por claves, por valores o por pares.
 *   - Un uso típico: contar cuántas veces aparece cada cosa.
 *
 * LA IDEA CLAVE
 *   En una lista se accede a los elementos por su POSICIÓN (0, 1, 2…).
 *   En un Map se accede a cada valor por su CLAVE, como en un diccionario:
 *
 *       "Ana"   → 8.5           clave: el nombre del alumno
 *       "Luis"  → 6.0           valor: su nota
 *       "Eva"   → 9.25
 *
 *   - Las claves NO se repiten: si se añade una clave que ya existe, su valor
 *     se sustituye. Los valores sí se pueden repetir.
 *   - Se declara con dos tipos: Map<TipoClave, TipoValor>. Como en las listas,
 *     tienen que ser objetos: Map<String, Double>, no Map<String, double>.
 *
 * IMPLEMENTACIONES
 *   HashMap        la más rápida; no garantiza ningún orden
 *   LinkedHashMap  mantiene el orden en que se añadieron las claves
 *   TreeMap        ordena las claves (de menor a mayor, o alfabéticamente)
 *
 * @author José Manuel Martínez
 */
public class R4Map {

    public static void main(String[] args) {

        // =====================================================================
        // 1. CREAR Y AÑADIR: put(clave, valor)
        // =====================================================================
        System.out.println("=== 1. Crear y añadir ===");
        Map<String, Double> notas = new LinkedHashMap<>();
        notas.put("Ana", 8.5);
        notas.put("Luis", 6.0);
        notas.put("Eva", 9.25);
        System.out.println("notas = " + notas);          // {Ana=8.5, Luis=6.0, Eva=9.25}
        // Clave repetida: NO se añade otra; se SUSTITUYE el valor.
        notas.put("Luis", 7.0);
        System.out.println("Tras put(\"Luis\", 7.0): " + notas);
        // putIfAbsent solo añade si la clave todavía no existe.
        notas.putIfAbsent("Ana", 0.0);     // Ana ya existe: no cambia
        notas.putIfAbsent("Juan", 5.5);    // Juan no existe: se añade
        System.out.println("Tras putIfAbsent:    " + notas);
        System.out.println();

        // =====================================================================
        // 2. CONSULTAR
        // =====================================================================
        System.out.println("=== 2. Consultar ===");
        System.out.println("get(\"Eva\"):              " + notas.get("Eva"));
        System.out.println("get(\"Pepe\"):             " + notas.get("Pepe"));          // null: no existe
        System.out.println("getOrDefault(\"Pepe\", 0): " + notas.getOrDefault("Pepe", 0.0));
        System.out.println("containsKey(\"Ana\"):      " + notas.containsKey("Ana"));
        System.out.println("containsValue(9.25):     " + notas.containsValue(9.25));
        System.out.println("size():                  " + notas.size());
        System.out.println();

        // =====================================================================
        // 3. MODIFICAR Y BORRAR
        // =====================================================================
        System.out.println("=== 3. Modificar y borrar ===");
        notas.replace("Juan", 6.5);                       // cambia el valor de una clave existente
        notas.put("Eva", notas.get("Eva") + 0.5);         // subir medio punto a Eva
        notas.remove("Luis");                             // borra la clave y su valor
        System.out.println(notas);
        System.out.println();

        // =====================================================================
        // 4. RECORRER UN MAP
        //    keySet()  → las claves      values() → los valores
        //    entrySet() → los pares; cada par tiene getKey() y getValue()
        // =====================================================================
        System.out.println("=== 4. Recorrer ===");
        System.out.println("Claves:  " + notas.keySet());
        System.out.println("Valores: " + notas.values());

        // Recorrer los pares: la forma más completa.
        for (Map.Entry<String, Double> par : notas.entrySet()) {
            System.out.printf("%-6s → %5.2f%n", par.getKey(), par.getValue());
        }

        // Media de todos los valores.
        double suma = 0;
        for (double nota : notas.values()) {
            suma += nota;
        }
        System.out.printf("Media: %.2f%n", suma / notas.size());
        System.out.println();

        // =====================================================================
        // 5. EL ORDEN DEPENDE DE LA IMPLEMENTACIÓN
        // =====================================================================
        System.out.println("=== 5. HashMap, LinkedHashMap y TreeMap ===");
        Map<String, Integer> hash = new HashMap<>();
        Map<String, Integer> enlazado = new LinkedHashMap<>();
        Map<String, Integer> arbol = new TreeMap<>();
        String[] ciudades = {"Totana", "Lorca", "Murcia", "Águilas", "Cartagena"};
        int[] habitantesMiles = {34, 97, 470, 36, 218};
        for (int i = 0; i < ciudades.length; i++) {
            hash.put(ciudades[i], habitantesMiles[i]);
            enlazado.put(ciudades[i], habitantesMiles[i]);
            arbol.put(ciudades[i], habitantesMiles[i]);
        }
        System.out.println("HashMap:       " + hash);        // orden interno, impredecible
        System.out.println("LinkedHashMap: " + enlazado);    // orden de inserción
        System.out.println("TreeMap:       " + arbol);       // orden alfabético (las tildes, al final)
        System.out.println();

        // =====================================================================
        // 6. USO TÍPICO: CONTAR APARICIONES
        //    Para cada palabra, se suma 1 a lo que ya había. Si la palabra todavía
        //    no está, getOrDefault devuelve 0 y empieza a contar desde ahí.
        // =====================================================================
        System.out.println("=== 6. Contar palabras ===");
        String frase = "el perro y el gato y el pez";
        Map<String, Integer> contador = new TreeMap<>();
        for (String palabra : frase.split(" ")) {
            contador.put(palabra, contador.getOrDefault(palabra, 0) + 1);
        }
        System.out.println(contador);    // {el=3, gato=1, perro=1, pez=1, y=2}
        System.out.println();

        // =====================================================================
        // 7. VALORES QUE SON LISTAS Y Map.of
        // =====================================================================
        System.out.println("=== 7. Un Map con listas y Map.of ===");
        // Cada alumno tiene una LISTA de notas.
        Map<String, List<Integer>> notasPorAlumno = new LinkedHashMap<>();
        notasPorAlumno.put("Ana", new ArrayList<>(List.of(7, 8)));
        notasPorAlumno.put("Luis", new ArrayList<>(List.of(5)));
        notasPorAlumno.get("Luis").add(6);           // se obtiene la lista y se le añade una nota
        System.out.println(notasPorAlumno);          // {Ana=[7, 8], Luis=[5, 6]}

        // Map.of crea un Map INMUTABLE (como List.of): no admite put ni remove.
        Map<String, String> capitales = Map.of("España", "Madrid", "Francia", "París");
        System.out.println("Capital de Francia: " + capitales.get("Francia"));
        // capitales.put("Italia", "Roma");   → UnsupportedOperationException
    }
}

/*
 * PRUEBA TÚ
 *   1. Crea un Map con el precio de 4 productos. Sube un 10 % el precio de uno
 *      y muestra todos los productos con printf, ordenados alfabéticamente.
 *   2. Cuenta cuántas veces aparece cada letra en la palabra "programacion".
 *   3. ¿Qué devuelve put si la clave ya existía? Muéstralo con println(notas.put(…)).
 *   4. Crea un Map<String, List<String>> con los módulos de cada curso de DAW.
 */
