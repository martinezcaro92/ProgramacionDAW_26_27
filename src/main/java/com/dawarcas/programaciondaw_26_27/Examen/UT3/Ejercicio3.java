package es.iesramonarcas.ut3.examen;

import java.util.ArrayList;
import java.util.List;

/**
 * Ejercicio 3 · Tiempos por vuelta en el circuito de Tercia (4 puntos).
 *
 * <p>Array de tiempos en segundos: recorrido invertido, media, mejor y peor
 * vuelta, paso a una lista dinámica, inserción de tiempos olvidados y consultas.</p>
 *
 * @author José Manuel Martínez
 */
public class Ejercicio3 {

    public static void main(String[] args) {

        // Apartado a) (0,75 puntos)
        // Todos los tiempos del día en segundos, sin distinguir tandas:
        // tanda 1 (66, 63, 62), tanda 2 (65, 59, 63) y tanda 3 (58, 59).
        int[] tiempos = {66, 63, 62, 65, 59, 63, 58, 59};

        // Apartado b) (0,5 puntos)
        // for tradicional invertido: del último tiempo de la tanda 3 al primero de la tanda 1.
        // Salida (una línea por tiempo): 59, 58, 63, 59, 65, 62, 63, 66
        for (int i = tiempos.length - 1; i >= 0; i--) {
            System.out.println(tiempos[i] + " segundos");
        }

        // Apartado c) (0,5 puntos)
        // Media dinámica con tiempos.length. El casting a double evita la división entera.
        // Salida: Tiempo medio por vuelta: 61,8750 segundos
        int suma = 0;
        for (int i = 0; i < tiempos.length; i++) {
            suma += tiempos[i];
        }
        double media = (double) suma / tiempos.length;
        System.out.printf("Tiempo medio por vuelta: %.4f segundos%n", media);

        // Apartado d) (0,5 puntos)
        // Mínimo y máximo sin ordenar el array (Arrays.sort cambiaría su orden).
        // Salida:
        //   Tiempo más rápido: 58 segundos
        //   Tiempo más lento: 66 segundos
        int masRapido = tiempos[0];
        int masLento = tiempos[0];
        for (int t : tiempos) {
            masRapido = Math.min(masRapido, t);
            masLento = Math.max(masLento, t);
        }
        System.out.println("Tiempo más rápido: " + masRapido + " segundos");
        System.out.println("Tiempo más lento: " + masLento + " segundos");

        // Apartado e) (0,5 puntos)
        // Lista dinámica rellenada con un for-each. Autoboxing: cada int se guarda como Integer.
        // Salida: [66, 63, 62, 65, 59, 63, 58, 59]
        List<Integer> lista = new ArrayList<>();
        for (int t : tiempos) {
            lista.add(t);
        }
        System.out.println(lista);

        // Apartado f) (0,75 puntos)
        // Cuarto tiempo de la tanda 2 (1 min 1 s = 61 s): va en la posición 6, tras 66, 63, 62, 65, 59, 63.
        // Primera medición de la tanda 1 (1 min 10 s = 70 s): va en la posición 0.
        // Se inserta primero el de la posición mayor para que el índice 6 no se desplace.
        // Salida: [70, 66, 63, 62, 65, 59, 63, 61, 58, 59]
        lista.add(6, 61);
        lista.add(0, 70);
        System.out.println(lista);

        // Apartado g) (0,5 puntos)
        // isEmpty() indica si la lista está vacía; indexOf() devuelve el índice de un elemento.
        // Salida:
        //   ¿Lista vacía? false
        //   Índice de 70 segundos: 0
        System.out.println("¿Lista vacía? " + lista.isEmpty());
        System.out.println("Índice de 70 segundos: " + lista.indexOf(70));
    }
}
