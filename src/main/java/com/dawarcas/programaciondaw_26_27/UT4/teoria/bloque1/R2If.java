package com.dawarcas.programaciondaw_26_27.UT4.teoria.bloque1;

/**
 * UT4 · Bloque 1 · Estructuras condicionales
 * Recurso 2 · if, if-else, if en cascada y errores frecuentes
 *
 * QUÉ VAS A APRENDER
 *   - Las tres formas del if: simple, doble (if-else) y múltiple (en cascada).
 *   - Cómo escribir bien los rangos en un if en cascada.
 *   - Los if anidados.
 *   - Los errores más frecuentes: el punto y coma, las llaves y el orden.
 *
 * DE PSEINT A JAVA
 *   Si cond Entonces … FinSi              → if (cond) { … }
 *   Si cond Entonces … SiNo … FinSi       → if (cond) { … } else { … }
 *   La condición va SIEMPRE entre paréntesis y debe dar un boolean.
 *
 * CÓMO USARLO
 *   Los ejemplos usan variables con valores fijos. Cambia los valores y vuelve
 *   a ejecutar para ver cómo cambia el camino que sigue el programa.
 *
 * @author José Manuel Martínez
 */
public class R2If {

    public static void main(String[] args) {

        // =====================================================================
        // 1. if SIMPLE: hace algo SOLO si se cumple la condición.
        //    Si no se cumple, no hace nada y sigue después de la llave de cierre.
        // =====================================================================
        System.out.println("=== 1. if simple ===");
        double nota = 9.5;
        if (nota >= 9) {
            System.out.println("¡Enhorabuena, matrícula de honor posible!");
        }
        System.out.println("Esta línea se ejecuta siempre");
        System.out.println();

        // =====================================================================
        // 2. if-else: elige entre DOS caminos. Siempre se ejecuta uno de los dos,
        //    nunca los dos ni ninguno.
        // =====================================================================
        System.out.println("=== 2. if-else ===");
        int numero = 7;
        if (numero % 2 == 0) {
            System.out.println(numero + " es par");
        } else {
            System.out.println(numero + " es impar");
        }
        System.out.println();

        // =====================================================================
        // 3. if EN CASCADA (if / else if / else): elige entre VARIOS caminos.
        //    Las condiciones se comprueban de ARRIBA ABAJO y se ejecuta SOLO el
        //    bloque de la PRIMERA que se cumple; el resto se salta.
        //
        //    Por eso, con RANGOS ordenados, cada condición solo necesita el límite
        //    superior: si llegamos al segundo else if, ya sabemos que nota >= 5.
        //
        //       0 ──── 5 ──── 6 ──── 7 ──── 9 ──── 10
        //       Insuf.  Suf.   Bien  Notable  Sobresaliente
        //
        //    Se prueba con varias notas a la vez recorriendo un array (UT3).
        // =====================================================================
        System.out.println("=== 3. if en cascada (rangos) ===");
        double[] notasPrueba = {-1, 3.5, 5, 6.75, 8, 9, 10, 11};
        for (double n : notasPrueba) {
            String calificacion;
            if (n < 0 || n > 10) {             // primero, descartar lo que no es válido
                calificacion = "Nota no válida";
            } else if (n < 5) {
                calificacion = "Insuficiente";
            } else if (n < 6) {                 // aquí ya se sabe que n >= 5
                calificacion = "Suficiente";
            } else if (n < 7) {
                calificacion = "Bien";
            } else if (n < 9) {
                calificacion = "Notable";
            } else {                            // ninguna anterior: n entre 9 y 10
                calificacion = "Sobresaliente";
            }
            System.out.printf("%6.2f → %s%n", n, calificacion);
        }
        System.out.println();

        // =====================================================================
        // 4. if ANIDADOS: un if dentro de otro.
        //    Útil cuando una segunda pregunta solo tiene sentido si la primera
        //    se cumple. Muchas veces se puede simplificar con &&.
        // =====================================================================
        System.out.println("=== 4. if anidados ===");
        int edad = 20;
        boolean tieneCarne = false;
        if (edad >= 18) {
            if (tieneCarne) {
                System.out.println("Puede conducir");
            } else {
                System.out.println("Es mayor de edad, pero necesita el carné");
            }
        } else {
            System.out.println("Es menor de edad: no puede conducir");
        }
        System.out.println();

        // =====================================================================
        // 5. ERRORES FRECUENTES
        // =====================================================================
        System.out.println("=== 5. Errores frecuentes ===");

        // (a) PUNTO Y COMA DETRÁS DEL if. Compila sin avisar, pero el ; termina
        //     el if (una sentencia vacía) y el bloque de llaves se ejecuta SIEMPRE.
        int temperatura = 10;
        if (temperatura > 30); {
            System.out.println("(a) «Hace calor»… con 10 grados: el ; ha roto el if");
        }

        // (b) OLVIDAR LAS LLAVES. Sin llaves, el if solo afecta a la PRIMERA
        //     sentencia. La sangría engaña: la segunda línea se ejecuta siempre.
        int saldo = 50;
        if (saldo < 0)
            System.out.println("(b) Saldo negativo");
            System.out.println("(b) Aviso enviado al banco… ¡con saldo positivo!");
        // Consejo: pon SIEMPRE llaves, aunque el bloque tenga una sola línea.

        // (c) RANGOS EN MAL ORDEN. La primera condición «se come» a las demás:
        //     con nota 9.5, n >= 5 ya es true y nunca se llega a la de 9.
        if (nota >= 5) {
            System.out.println("(c) Con 9.5 sale «Aprobado» y nunca «Sobresaliente»");
        } else if (nota >= 9) {
            System.out.println("Sobresaliente");   // inalcanzable
        }
        // En una cascada, ordena los rangos de menor a mayor (con <) o de
        // mayor a menor (con >=), pero sin saltarte el orden.

        // (d) else SIN if: un else debe ir justo detrás de la llave del if.
        //     if (x > 0) else { … }    → 'else' without 'if'

        // (e) Comparar un boolean con true: funciona, pero sobra.
        //     if (tieneCarne == true)  →  mejor: if (tieneCarne)
        //     if (tieneCarne == false) →  mejor: if (!tieneCarne)

        // (f) Usar = en lugar de ==:
        //     if (edad = 18)  → incompatible types: int cannot be converted to boolean
    }
}

/*
 * PRUEBA TÚ
 *   1. Cambia la nota del apartado 1 a 8 y ejecuta. ¿Qué líneas desaparecen?
 *   2. Escribe un if en cascada que clasifique una temperatura en «Frío»
 *      (menos de 15), «Templado» (de 15 a 25) y «Calor» (más de 25).
 *   3. Reescribe el apartado 4 sin anidar, usando && y else if.
 *   4. Corrige los errores (a), (b) y (c) del apartado 5.
 */
