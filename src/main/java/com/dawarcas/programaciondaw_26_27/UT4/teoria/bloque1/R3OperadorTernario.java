package com.dawarcas.programaciondaw_26_27.UT4.teoria.bloque1;

/**
 * UT4 · Bloque 1 · Estructuras condicionales
 * Recurso 3 · El operador ternario
 *
 * QUÉ VAS A APRENDER
 *   - Qué es el operador ternario y cómo se lee.
 *   - Ejemplos de complejidad creciente: textos, números, plurales, cálculos
 *     y ternarios encadenados.
 *   - Cuándo usarlo y cuándo es mejor un if.
 *
 * LA IDEA CLAVE
 *   El ternario es un if-else que DEVUELVE UN VALOR:
 *
 *       condición ? valorSiTrue : valorSiFalse
 *
 *   Se lee: «¿se cumple la condición? Si es así, este valor; si no, este otro».
 *   Se llama ternario porque tiene tres partes.
 *
 *   Con if-else:                         Con ternario:
 *     String r;                            String r = nota >= 5 ? "Apto" : "No apto";
 *     if (nota >= 5) { r = "Apto"; }
 *     else { r = "No apto"; }
 *
 * @author José Manuel Martínez
 */
public class R3OperadorTernario {

    public static void main(String[] args) {

        // =====================================================================
        // NIVEL 1 · ELEGIR UN TEXTO
        // =====================================================================
        System.out.println("=== Nivel 1: elegir un texto ===");
        double nota = 6.5;
        String resultado = nota >= 5 ? "Apto" : "No apto";
        System.out.println("Nota " + nota + ": " + resultado);

        int numero = 8;
        System.out.println(numero + " es " + (numero % 2 == 0 ? "par" : "impar"));
        // Dentro de una concatenación, el ternario va ENTRE PARÉNTESIS: si no,
        // el + se haría antes que la condición.
        System.out.println();

        // =====================================================================
        // NIVEL 2 · ELEGIR UN NÚMERO
        // =====================================================================
        System.out.println("=== Nivel 2: elegir un número ===");
        int a = 12;
        int b = 30;
        int mayor = a > b ? a : b;              // equivale a Math.max(a, b)
        int valorAbsoluto = a - b >= 0 ? a - b : b - a;
        System.out.println("Mayor de " + a + " y " + b + ": " + mayor);
        System.out.println("Distancia entre " + a + " y " + b + ": " + valorAbsoluto);

        int edad = 70;
        double precioEntrada = edad < 12 || edad >= 65 ? 4.0 : 7.5;
        System.out.printf("Entrada para %d años: %.2f €%n", edad, precioEntrada);
        System.out.println();

        // =====================================================================
        // NIVEL 3 · DETALLES DE UN MENSAJE: plurales y signos
        // =====================================================================
        System.out.println("=== Nivel 3: plurales y formatos ===");
        int[] cantidades = {0, 1, 5};
        for (int c : cantidades) {
            System.out.println("Hay " + c + (c == 1 ? " alumno" : " alumnos")
                    + " en la lista" + (c == 0 ? " (vacía)" : ""));
        }
        double saldo = -25.5;
        System.out.printf("Saldo: %s%.2f €%n", saldo >= 0 ? "+" : "", saldo);
        System.out.println();

        // =====================================================================
        // NIVEL 4 · UN TERNARIO DENTRO DE UN CÁLCULO
        //    Envío gratis a partir de 50 €; si no, 4,95 €.
        // =====================================================================
        System.out.println("=== Nivel 4: dentro de un cálculo ===");
        double compra = 42.30;
        final double GASTOS_ENVIO = 4.95;
        double total = compra + (compra >= 50 ? 0 : GASTOS_ENVIO);
        System.out.printf("Compra: %.2f € · Total con envío: %.2f €%n", compra, total);
        // Año bisiesto: días de febrero.
        int anio = 2028;
        boolean bisiesto = (anio % 4 == 0 && anio % 100 != 0) || anio % 400 == 0;
        int diasFebrero = bisiesto ? 29 : 28;
        System.out.println("Febrero de " + anio + " tiene " + diasFebrero + " días");
        System.out.println();

        // =====================================================================
        // NIVEL 5 · TERNARIOS ENCADENADOS (equivalen a un if en cascada)
        //    Se escriben uno por línea para que se puedan leer. Con más de dos o
        //    tres casos, un if en cascada suele ser más claro.
        // =====================================================================
        System.out.println("=== Nivel 5: ternarios encadenados ===");
        int[] temperaturas = {-3, 12, 22, 35};
        for (int t : temperaturas) {
            String sensacion = t < 0  ? "Bajo cero"
                             : t < 15 ? "Frío"
                             : t < 30 ? "Agradable"
                             :          "Calor";
            System.out.println(t + " ºC → " + sensacion);
        }
        System.out.println();

        // =====================================================================
        // CUÁNDO USARLO Y ERRORES FRECUENTES
        //   - Úsalo para ELEGIR UN VALOR entre dos. Si cada camino tiene que HACER
        //     varias cosas (varias sentencias), usa if-else.
        //   - Los dos valores deben ser de tipos compatibles:
        //       String r = nota >= 5 ? "Apto" : 0;
        //       → incompatible types: bad type in conditional expression
        //   - El ternario no es una sentencia por sí solo: no puede ir suelto.
        //       nota >= 5 ? System.out.println("A") : System.out.println("B");  → error
        // =====================================================================
    }
}

/*
 * PRUEBA TÚ
 *   1. Con un ternario, guarda en una variable el menor de dos números.
 *   2. Muestra «1 mensaje nuevo» o «N mensajes nuevos» según la cantidad.
 *   3. Calcula el precio final: 20 % de descuento si el cliente es socio
 *      (boolean), sin descuento si no lo es.
 *   4. Reescribe el nivel 5 con un if en cascada. ¿Cuál te parece más claro?
 */
