package com.dawarcas.programaciondaw_26_27.UT4.teoria.bloque1;

/**
 * UT4 · Bloque 1 · Estructuras condicionales
 * Recurso 1 · Operadores relacionales y lógicos
 *
 * QUÉ VAS A APRENDER
 *   - Los operadores que comparan dos valores (relacionales).
 *   - Los operadores que combinan condiciones (lógicos): &&, || y !.
 *   - La evaluación en cortocircuito y para qué sirve.
 *   - El orden en que se evalúan (precedencia).
 *   - Los errores más frecuentes al escribir condiciones.
 *
 * LA IDEA CLAVE
 *   Toda estructura condicional (if, ternario, while…) depende de una
 *   CONDICIÓN: una expresión cuyo resultado es un boolean, true o false.
 *   Los operadores relacionales y lógicos son las piezas para construirlas.
 *
 * OPERADORES RELACIONALES (comparan y dan true o false)
 *   ==  igual a          !=  distinto de
 *   <   menor que        <=  menor o igual que
 *   >   mayor que        >=  mayor o igual que
 *
 * OPERADORES LÓGICOS (combinan condiciones)
 *   &&  Y   → true solo si las DOS son true
 *   ||  O   → true si AL MENOS UNA es true
 *   !   NO  → invierte: !true es false y !false es true
 *
 * @author José Manuel Martínez
 */
public class R1Operadores {

    public static void main(String[] args) {

        // =====================================================================
        // 1. OPERADORES RELACIONALES
        //    El resultado de una comparación se puede guardar en un boolean.
        // =====================================================================
        System.out.println("=== 1. Operadores relacionales ===");
        int edad = 17;
        double nota = 5.0;
        System.out.println("edad == 18: " + (edad == 18));     // false
        System.out.println("edad != 18: " + (edad != 18));     // true
        System.out.println("edad < 18:  " + (edad < 18));      // true
        System.out.println("nota >= 5:  " + (nota >= 5));      // true: 5 es mayor O IGUAL
        System.out.println("nota > 5:   " + (nota > 5));       // false
        boolean esMenor = edad < 18;
        System.out.println("esMenor = " + esMenor);
        // Los char también se comparan (por su código): 'a' < 'b'
        System.out.println("'a' < 'b':  " + ('a' < 'b'));      // true
        System.out.println();

        // =====================================================================
        // 2. OPERADORES LÓGICOS Y SUS TABLAS DE VERDAD
        // =====================================================================
        System.out.println("=== 2. Tablas de verdad ===");
        boolean[] valores = {true, false};
        System.out.printf("%-7s%-7s%-9s%-9s%-7s%n", "a", "b", "a && b", "a || b", "!a");
        for (boolean a : valores) {
            for (boolean b : valores) {
                System.out.printf("%-7b%-7b%-9b%-9b%-7b%n", a, b, a && b, a || b, !a);
            }
        }
        System.out.println();

        // =====================================================================
        // 3. COMBINAR CONDICIONES: RANGOS Y EJEMPLOS REALES
        // =====================================================================
        System.out.println("=== 3. Combinar condiciones ===");
        int hora = 15;
        // «Está entre 8 y 14» → mayor o igual que 8 Y menor o igual que 14.
        boolean horarioClase = hora >= 8 && hora <= 14;
        // «Fuera del rango» → menor que 8 O mayor que 14 (o, más fácil: !horarioClase).
        boolean fueraDeClase = hora < 8 || hora > 14;
        System.out.println("hora = " + hora + " · ¿en clase? " + horarioClase + " · ¿fuera? " + fueraDeClase);

        // Entrada reducida en el cine: menores de 12 o mayores de 65.
        int edadCliente = 70;
        boolean reducida = edadCliente < 12 || edadCliente > 65;
        System.out.println("Edad " + edadCliente + " · ¿entrada reducida? " + reducida);

        // Año bisiesto (ejercicio 1.3): divisible entre 4 y no entre 100, o entre 400.
        int anio = 2024;
        boolean bisiesto = (anio % 4 == 0 && anio % 100 != 0) || anio % 400 == 0;
        System.out.println(anio + " · ¿bisiesto? " + bisiesto);
        System.out.println();

        // =====================================================================
        // 4. EVALUACIÓN EN CORTOCIRCUITO
        //    && y || dejan de evaluar en cuanto saben el resultado:
        //      false && …  → es false, no mira la parte derecha
        //      true  || …  → es true,  no mira la parte derecha
        //    Sirve para PROTEGER la parte derecha: aquí evita dividir entre 0,
        //    que detendría el programa con ArithmeticException.
        // =====================================================================
        System.out.println("=== 4. Cortocircuito ===");
        int divisor = 0;
        boolean resultado = divisor != 0 && 10 / divisor > 2;   // la división no se hace
        System.out.println("divisor != 0 && 10 / divisor > 2 → " + resultado);
        // Si se escribe al revés (10 / divisor > 2 && divisor != 0), primero se
        // divide entre 0 y el programa se detiene. El orden importa.
        System.out.println();

        // =====================================================================
        // 5. PRECEDENCIA: QUÉ SE EVALÚA ANTES
        //    1.º !    2.º aritméticos (* / % y luego + -)    3.º < <= > >=
        //    4.º == !=    5.º &&    6.º ||
        //    && va antes que ||, igual que la multiplicación va antes que la suma.
        //    En caso de duda, paréntesis: además hacen la condición más legible.
        // =====================================================================
        System.out.println("=== 5. Precedencia ===");
        boolean x = true || false && false;      // true || (false && false) → true
        boolean y = (true || false) && false;    // true && false → false
        System.out.println("true || false && false   = " + x);
        System.out.println("(true || false) && false = " + y);
        System.out.println();

        // =====================================================================
        // 6. LEYES DE DE MORGAN: NEGAR UNA CONDICIÓN COMPUESTA
        //    !(a && b)  es lo mismo que  !a || !b
        //    !(a || b)  es lo mismo que  !a && !b
        //    Ejemplo: «NO está entre 0 y 10» = !(n >= 0 && n <= 10) = n < 0 || n > 10
        //    Muy útil al traducir un Repetir…Hasta Que de PSeInt a un do-while.
        // =====================================================================
        System.out.println("=== 6. De Morgan ===");
        int n = 12;
        System.out.println("!(n >= 0 && n <= 10) = " + !(n >= 0 && n <= 10));
        System.out.println("n < 0 || n > 10      = " + (n < 0 || n > 10));
        System.out.println();

        // =====================================================================
        // 7. ERRORES FRECUENTES
        // =====================================================================
        System.out.println("=== 7. Errores frecuentes ===");
        // (a) Encadenar comparaciones como en matemáticas:
        //     boolean r = 0 < n < 10;   → bad operand types for binary operator '<'
        //     (0 < n da un boolean, y un boolean no se puede comparar con 10).
        //     Correcto: 0 < n && n < 10
        //
        // (b) Confundir = (asignar) con == (comparar):
        //     if (n = 5)   → incompatible types: int cannot be converted to boolean
        //
        // (c) Comparar textos con ==: funciona «a veces». Se usa equals
        //     (recurso R4CompararString).
        //
        // (d) Comparar decimales con ==: los double no son exactos.
        System.out.println("0.1 + 0.2 == 0.3 → " + (0.1 + 0.2 == 0.3));                       // false
        // Solución: comprobar que la diferencia es muy pequeña.
        System.out.println("|0.1 + 0.2 - 0.3| < 0.000001 → " + (Math.abs(0.1 + 0.2 - 0.3) < 0.000001)); // true
        //
        // (e) Usar & o | (un solo símbolo) en lugar de && o ||: también funcionan
        //     con boolean, pero NO hacen cortocircuito (evalúan siempre las dos
        //     partes). Usa siempre && y ||.
    }
}

/*
 * PRUEBA TÚ
 *   1. Escribe la condición «la nota es válida» (entre 0 y 10, ambos incluidos)
 *      y la contraria, de dos formas: con ! y con De Morgan.
 *   2. Un usuario puede entrar si es mayor de edad y (tiene entrada o es socio).
 *      Declara los tres datos y escribe la condición. ¿Son necesarios los paréntesis?
 *   3. ¿Qué da !(5 > 3) || 2 == 2 && 1 > 4? Resuélvelo a mano y compruébalo.
 *   4. Cambia el orden de las condiciones del apartado 4 y ejecuta. ¿Qué pasa?
 */
