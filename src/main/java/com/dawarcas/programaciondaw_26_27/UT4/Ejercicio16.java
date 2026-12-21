package com.dawarcas.programaciondaw_26_27.UT4;

/**
 * UT4 · Programación estructurada en Java (RA3)
 * Bloque 1 · Estructuras condicionales
 * Ejercicio 1.6 · Traza: ¿qué imprime? (Medio · Por parejas · 15 min)
 *
 * ENUNCIADO
 *   - Por parejas, escribid en papel lo que imprime cada caso (A, B, C y D)
 *     del código de este programa.
 *   - Justificad la respuesta con lo visto en el bloque.
 *   - Después, ejecutad la clase en NetBeans y comparad.
 *   - Cada caso esconde una trampa.
 *
 * SOLUCIÓN (no la mires hasta haber escrito tu predicción)
 *   A: Mediano
 *      Un else se empareja siempre con el if MÁS CERCANO que no tenga else,
 *      aunque la sangría haga pensar otra cosa. Aquí pertenece a if (x > 10).
 *      Como x = 7: 7 > 5 sí, 7 > 10 no → se ejecuta el else.
 *      Con llaves no hay dudas: por eso conviene ponerlas siempre.
 *   B: false true
 *      toLowerCase() crea un objeto String NUEVO. == compara si son el mismo
 *      objeto (false) y equals compara el texto (true).
 *   C: dos tres
 *      Con opcion = 2 se entra por el case 2 y, como no hay break, la
 *      ejecución «cae» al case 3, que sí tiene break.
 *   D: Sin división
 *      Cortocircuito: como b != 0 es false, && ya sabe que el resultado es
 *      false y NO evalúa a / b. Por eso no hay división entre 0.
 *
 * ERRORES DE RAZONAMIENTO TÍPICOS
 *   A: pensar que el else pertenece al primer if por la sangría.
 *   B: esperar «true true».
 *   C: esperar solo «dos».
 *   D: pensar que el programa se detiene por dividir entre 0.
 *
 * AMPLIACIÓN
 *   Cada pareja inventa un quinto caso con trampa para otra pareja.
 *
 * @author José Manuel Martínez
 */
public class Ejercicio16 {

    public static void main(String[] args) {

        // Caso A: ¿a qué if pertenece el else?
        // (La sangría está puesta a propósito para engañar.)
        int x = 7;
        System.out.print("A: ");
        if (x > 5)
            if (x > 10)
                System.out.println("Grande");
        else
            System.out.println("Mediano");

        // Caso B: == compara referencias y equals compara contenido.
        String s1 = "hola";
        String s2 = "HOLA".toLowerCase();
        System.out.println("B: " + (s1 == s2) + " " + s1.equals(s2));

        // Caso C: un switch con un break que falta.
        int opcion = 2;
        System.out.print("C: ");
        switch (opcion) {
            case 1:
                System.out.print("uno ");
            case 2:
                System.out.print("dos ");
            case 3:
                System.out.print("tres ");
                break;
        }
        System.out.println();

        // Caso D: ¿se llega a dividir entre 0?
        int a = 5, b = 0;
        if (b != 0 && a / b > 1) {
            System.out.println("D: Grande");
        } else {
            System.out.println("D: Sin división");
        }
    }
}
