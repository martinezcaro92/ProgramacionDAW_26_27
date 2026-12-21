package com.dawarcas.programaciondaw_26_27.UT4.teoria.bloque1;

/**
 * UT4 · Bloque 1 · Estructuras condicionales
 * Recurso 5 · switch / case y la importancia del break
 *
 * QUÉ VAS A APRENDER
 *   - Cómo funciona un switch y cuándo conviene en lugar de un if en cascada.
 *   - Qué hace el break y qué pasa si se olvida.
 *   - Cómo agrupar varios casos para que hagan lo mismo.
 *   - Qué tipos se pueden usar y qué errores da el compilador.
 *
 * LA IDEA CLAVE
 *   Un switch compara UNA variable con una lista de valores concretos y
 *   salta al case que coincide. Equivale al Segun de PSeInt.
 *
 *       switch (variable) {
 *           case valor1:
 *               sentencias;
 *               break;          ← sale del switch
 *           case valor2:
 *               sentencias;
 *               break;
 *           default:            ← si no coincide ningún case (opcional)
 *               sentencias;
 *       }
 *
 *   ¿switch o if? El switch sirve para comparar con valores EXACTOS
 *   (opción 1, 2, 3…; "lunes", "martes"…). Para RANGOS (nota < 5, edad >= 18)
 *   hay que usar if.
 *
 * @author José Manuel Martínez
 */
public class R5SwitchClasico {

    public static void main(String[] args) {

        // =====================================================================
        // 1. UN switch BÁSICO CON int: un menú de opciones
        // =====================================================================
        System.out.println("=== 1. switch básico ===");
        int opcion = 2;
        switch (opcion) {
            case 1:
                System.out.println("Opción 1: Nueva partida");
                break;
            case 2:
                System.out.println("Opción 2: Cargar partida");
                break;
            case 3:
                System.out.println("Opción 3: Ajustes");
                break;
            default:
                System.out.println("Opción no válida");
                break;   // en el último caso no es necesario, pero se suele poner
        }
        System.out.println();

        // =====================================================================
        // 2. LA IMPORTANCIA DEL break
        //    Un case es solo un PUNTO DE ENTRADA. Una vez dentro, Java ejecuta
        //    todas las sentencias hacia abajo hasta encontrar un break o el final
        //    del switch, ATRAVESANDO los demás case (en inglés, «fall-through»).
        //    Aquí se han quitado los break a propósito:
        // =====================================================================
        System.out.println("=== 2. Sin break ===");
        opcion = 2;
        switch (opcion) {
            case 1:
                System.out.println("Opción 1: Nueva partida");
            case 2:
                System.out.println("Opción 2: Cargar partida");     // entra aquí…
            case 3:
                System.out.println("Opción 3: Ajustes");            // …sigue aquí…
            default:
                System.out.println("Opción no válida");             // …y aquí
        }
        // Resultado: con opción 2 se ejecutan TRES mensajes. Olvidar un break es
        // uno de los errores más frecuentes, y el compilador no lo detecta.
        System.out.println();

        // =====================================================================
        // 3. AGRUPAR CASOS (aprovechando que no hay break)
        //    Varios case seguidos sin sentencias comparten el mismo código.
        // =====================================================================
        System.out.println("=== 3. Agrupar casos: días de cada mes ===");
        int mes = 4;
        int dias;
        switch (mes) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                dias = 31;
                break;
            case 4: case 6: case 9: case 11:
                dias = 30;
                break;
            case 2:
                dias = 28;   // sin contar los bisiestos
                break;
            default:
                dias = 0;
                System.out.println("Mes no válido");
                break;
        }
        System.out.println("El mes " + mes + " tiene " + dias + " días");
        // Desde Java 14 los valores también se pueden separar por comas en un
        // mismo case:   case 4, 6, 9, 11:
        System.out.println();

        // =====================================================================
        // 4. switch CON char Y CON String
        // =====================================================================
        System.out.println("=== 4. switch con char y String ===");
        char operador = '*';
        double a = 6;
        double b = 4;
        switch (operador) {
            case '+':
                System.out.println(a + " + " + b + " = " + (a + b));
                break;
            case '-':
                System.out.println(a + " - " + b + " = " + (a - b));
                break;
            case '*':
            case 'x':                       // dos símbolos para multiplicar
                System.out.println(a + " * " + b + " = " + (a * b));
                break;
            case '/':
                System.out.println(a + " / " + b + " = " + (a / b));
                break;
            default:
                System.out.println("Operador desconocido");
        }

        // Con String, el switch compara con equals (distingue mayúsculas).
        String dia = "sábado";
        switch (dia) {
            case "sábado":
            case "domingo":
                System.out.println(dia + ": fin de semana");
                break;
            default:
                System.out.println(dia + ": día laborable");
        }
        System.out.println();

        // =====================================================================
        // 5. REGLAS Y ERRORES DEL COMPILADOR
        //   - Tipos permitidos: int (y byte, short, char), String y enum.
        //     NO se permiten double, float, long ni boolean:
        //       switch (nota)  con double  → selector type double is not allowed
        //   - Cada case lleva un valor CONSTANTE (un literal o una constante final),
        //     nunca una variable ni una condición:
        //       case limite:   → constant expression required
        //       case nota > 5: → no es válido: para eso está el if
        //   - No puede haber dos case con el mismo valor:
        //       → duplicate case label
        //   - default es opcional y puede ir en cualquier posición, aunque lo
        //     habitual es ponerlo al final.
        // =====================================================================
    }
}

/*
 * PRUEBA TÚ
 *   1. Cambia opcion a 1 en el apartado 2. ¿Cuántos mensajes salen? ¿Y con 5?
 *   2. Haz un switch que, según el número de día (1-7), muestre su nombre.
 *   3. Añade al apartado 4 el operador '%' (resto).
 *   4. Escribe un switch con String que muestre el precio de «café», «té» o
 *      «zumo» y «Producto no disponible» para cualquier otro.
 */
