package com.dawarcas.programaciondaw_26_27.UT4.teoria.bloque2;

import java.util.Scanner;

/**
 * UT4 · Bloque 2 · Estructuras repetitivas
 * Recurso 2 · El bucle do-while: validar datos y menús
 *
 * ESTE PROGRAMA PIDE DATOS: escríbelos en la ventana Output y pulsa Intro.
 *
 * QUÉ VAS A APRENDER
 *   - En qué se diferencia el do-while del while.
 *   - Su uso más habitual: pedir un dato hasta que sea válido.
 *   - El esquema de menú: mostrar → leer opción → actuar → repetir.
 *   - Cómo traducir un Repetir … Hasta Que de PSeInt.
 *
 * LA IDEA CLAVE
 *   do-while ejecuta primero el cuerpo y DESPUÉS comprueba la condición, así
 *   que el cuerpo se ejecuta SIEMPRE AL MENOS UNA VEZ.
 *
 *       do {                              ┌──────────────┐
 *           sentencias;             ┌───→ │    cuerpo    │
 *       } while (condición);        │     └──────────────┘
 *               ↑                   │            │
 *       ¡punto y coma al final!     │     ┌──────────────┐
 *                                   └─true│ ¿condición?  │── false ──→ sigue
 *                                         └──────────────┘
 *
 *   ¿while o do-while? Si el cuerpo TIENE que hacerse una vez (pedir un dato,
 *   mostrar un menú) → do-while. Si puede que no haga falta ninguna vez → while.
 *
 * DE PSEINT A JAVA: ¡CUIDADO CON LA CONDICIÓN!
 *   PSeInt repite HASTA QUE la condición sea verdadera; Java repite MIENTRAS
 *   sea verdadera. Al traducir, hay que NEGAR la condición:
 *       Repetir … Hasta Que nota >= 0 Y nota <= 10
 *       do { … } while (nota < 0 || nota > 10);
 *
 * EJEMPLO DE EJECUCIÓN
 *   Nota (0-10): 12
 *     Fuera de rango. Inténtalo de nuevo.
 *   Nota (0-10): 8
 *   Nota aceptada: 8
 *   …
 *
 * @author José Manuel Martínez
 */
public class R2DoWhile {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // =====================================================================
        // 1. AL MENOS UNA VEZ: comparación con while
        //    La condición es false desde el principio en los dos bucles.
        // =====================================================================
        System.out.println("=== 1. while frente a do-while ===");
        int contador = 10;
        while (contador < 5) {
            System.out.println("while: esto no se ve");
        }
        do {
            System.out.println("do-while: esto se ve UNA vez aunque la condición sea false");
        } while (contador < 5);
        System.out.println();

        // =====================================================================
        // 2. VALIDAR UN DATO: pedirlo mientras NO sea válido
        //    La condición del while describe el dato INCORRECTO.
        // =====================================================================
        System.out.println("=== 2. Validar una nota ===");
        int nota;
        do {
            System.out.print("Nota (0-10): ");
            nota = sc.nextInt();
            if (nota < 0 || nota > 10) {     // mensaje de ayuda solo si es incorrecta
                System.out.println("  Fuera de rango. Inténtalo de nuevo.");
            }
        } while (nota < 0 || nota > 10);
        System.out.println("Nota aceptada: " + nota);
        System.out.println();

        // =====================================================================
        // 3. VALIDAR A PRUEBA DE LETRAS
        //    Si el usuario escribe «hola» en lugar de un número, nextInt detiene
        //    el programa (InputMismatchException). hasNextInt() comprueba ANTES
        //    si lo que hay es un entero; si no, next() descarta esa palabra.
        // =====================================================================
        System.out.println("=== 3. Validar sin que el programa se detenga ===");
        int edad;
        do {
            System.out.print("Edad (0-120): ");
            while (!sc.hasNextInt()) {        // mientras NO haya un entero…
                String basura = sc.next();    // …se lee la palabra y se descarta
                System.out.print("  «" + basura + "» no es un número. Edad (0-120): ");
            }
            edad = sc.nextInt();
        } while (edad < 0 || edad > 120);
        System.out.println("Edad aceptada: " + edad);
        System.out.println();

        // =====================================================================
        // 4. MENÚ: mostrar → leer opción → actuar → repetir hasta salir
        //    Es el esquema de casi todos los programas de consola.
        //    Combina do-while (repetir) con switch (actuar según la opción).
        // =====================================================================
        System.out.println("=== 4. Menú ===");
        int opcion;
        int puntos = 0;
        do {
            System.out.println("1. Sumar un punto  2. Ver puntos  0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    puntos++;
                    System.out.println("  Punto sumado");
                    break;
                case 2:
                    System.out.println("  Llevas " + puntos + " puntos");
                    break;
                case 0:
                    System.out.println("  Fin del programa");
                    break;
                default:
                    System.out.println("  Opción no válida");
                    break;
            }
        } while (opcion != 0);                // se repite mientras no se elija salir

        sc.close();

        // =====================================================================
        // ERRORES FRECUENTES
        //   - Olvidar el ; final: } while (opcion != 0)   → ';' expected
        //   - Escribir la condición de SALIDA en lugar de la de REPETIR:
        //       do { … } while (nota >= 0 && nota <= 10);   // repite con notas VÁLIDAS
        //   - Declarar la variable DENTRO del do: no existe en la condición.
        //       do { int n = sc.nextInt(); } while (n < 0);   → cannot find symbol
        //     Por eso nota, edad y opcion se declaran antes del bucle.
        // =====================================================================
    }
}

/*
 * PRUEBA TÚ
 *   1. Escribe «hola» en el apartado 2 y después en el 3. ¿Qué diferencia hay?
 *   2. Pide una contraseña hasta que el usuario escriba «daw2026» (con equals).
 *   3. Añade al menú la opción 3 «Restar un punto», sin bajar de 0.
 *   4. Traduce: Repetir Leer n Hasta Que n > 0 Y n % 2 = 0
 */
