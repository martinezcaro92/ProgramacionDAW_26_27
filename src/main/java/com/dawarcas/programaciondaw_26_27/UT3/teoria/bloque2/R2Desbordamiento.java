package com.dawarcas.programaciondaw_26_27.UT3.teoria.bloque2;

/**
 * UT3 · Bloque 2 · Tipos de datos primitivos
 * Recurso 2 · Valores límite y desbordamiento
 *
 * QUÉ VAS A APRENDER
 *   - Qué ocurre cuando un entero supera su valor máximo (desbordamiento).
 *   - Por qué el desbordamiento es peligroso: Java NO avisa.
 *   - Cómo evitarlo: elegir un tipo con más rango.
 *   - Los «límites» de los decimales: Infinity, NaN y la falta de precisión.
 *
 * LA IDEA CLAVE
 *   Los enteros funcionan como el cuentakilómetros de un coche: al pasar del
 *   valor máximo, vuelven a empezar por el mínimo. Si a Integer.MAX_VALUE
 *   (2147483647) le sumas 1, obtienes Integer.MIN_VALUE (-2147483648).
 *
 * @author José Manuel Martínez
 */
public class R2Desbordamiento {

    public static void main(String[] args) {

        // =====================================================================
        // 1. DESBORDAMIENTO DE UN int
        // =====================================================================
        System.out.println("=== 1. Desbordamiento de un int ===");
        int maximo = Integer.MAX_VALUE;
        System.out.println("Máximo de int:      " + maximo);
        System.out.println("Máximo + 1:         " + (maximo + 1));    // vuelve al mínimo
        System.out.println("Mínimo de int:      " + Integer.MIN_VALUE);
        System.out.println("Mínimo - 1:         " + (Integer.MIN_VALUE - 1)); // vuelve al máximo
        System.out.println();

        // =====================================================================
        // 2. UN CASO REAL: EL RESULTADO NO CABE
        //    50 000 × 50 000 = 2 500 000 000, que es mayor que el máximo de int.
        //    El programa no falla: simplemente da un número sin sentido.
        // =====================================================================
        System.out.println("=== 2. Un resultado que no cabe en int ===");
        int lado = 50000;
        int areaMal = lado * lado;              // se calcula en int y desborda
        long areaBien = (long) lado * lado;     // se calcula en long: cabe
        System.out.println("Con int:  " + areaMal);     // -1794967296
        System.out.println("Con long: " + areaBien);    // 2500000000
        // OJO: long areaMal2 = lado * lado; también desborda. La multiplicación se
        // hace en int ANTES de guardarse en el long. Hay que convertir un operando.
        System.out.println();

        // =====================================================================
        // 3. DESBORDAMIENTO EN TIPOS PEQUEÑOS (byte y short)
        //    Un byte va de -128 a 127. Con un casting se fuerza a meter un valor
        //    más grande y Java se queda con los 8 bits de la derecha.
        // =====================================================================
        System.out.println("=== 3. byte y short ===");
        byte b = (byte) 127;
        System.out.println("(byte) 127 = " + b);
        System.out.println("(byte) 128 = " + (byte) 128);      // -128
        System.out.println("(byte) 200 = " + (byte) 200);      // 200 - 256 = -56
        System.out.println("(short) 40000 = " + (short) 40000); // 40000 - 65536 = -25536
        // Sin casting, el compilador no deja asignar un valor que no cabe:
        // byte demasiado = 200;  → incompatible types: possible lossy conversion from int to byte
        System.out.println();

        // =====================================================================
        // 4. CÓMO DETECTARLO: Math.addExact, Math.multiplyExact…
        //    Hacen la operación y, si desborda, detienen el programa con
        //    ArithmeticException: integer overflow, en lugar de dar un valor erróneo.
        //    Quita las // para verlo:
        // =====================================================================
        System.out.println("=== 4. Math.addExact: quita las // del código para verlo ===");
        System.out.println();
        // System.out.println(Math.addExact(Integer.MAX_VALUE, 1));
        // System.out.println(Math.multiplyExact(lado, lado));

        // =====================================================================
        // 5. LOS DECIMALES NO DESBORDAN IGUAL: Infinity y NaN
        // =====================================================================
        System.out.println("=== 5. Límites de los decimales ===");
        System.out.println("Double.MAX_VALUE * 2 = " + (Double.MAX_VALUE * 2)); // Infinity
        System.out.println("5.0 / 0 = " + (5.0 / 0));       // Infinity
        System.out.println("-5.0 / 0 = " + (-5.0 / 0));     // -Infinity
        System.out.println("0.0 / 0 = " + (0.0 / 0));       // NaN: «no es un número»
        // Con enteros, dividir entre 0 SÍ detiene el programa:
        // System.out.println(5 / 0);   → ArithmeticException: / by zero
        System.out.println();

        // =====================================================================
        // 6. LOS DECIMALES NO SON EXACTOS
        //    double guarda los números en binario y algunos decimales (como 0,1)
        //    no se pueden representar de forma exacta. El error es muy pequeño,
        //    pero existe. Por eso no se usan double para el dinero en programas
        //    reales, y por eso se redondea al mostrar (printf con %.2f).
        // =====================================================================
        System.out.println("=== 6. Precisión de los decimales ===");
        System.out.println("0.1 + 0.2 = " + (0.1 + 0.2));           // 0.30000000000000004
        System.out.printf("Con printf: %.2f%n", 0.1 + 0.2);         // 0,30
        float f = 0.1f;
        double d = 0.1;
        System.out.println("float 0.1 visto como double: " + (double) f); // 0.10000000149011612
        System.out.println("double 0.1: " + d);
    }
}

/*
 * PRUEBA TÚ
 *   1. ¿Qué muestra System.out.println(Byte.MAX_VALUE + 1)? ¿Por qué NO sale -128?
 *      (Pista: Byte.MAX_VALUE + 1 se calcula como int.)
 *   2. Calcula los segundos que tiene un siglo (100 × 365 × 24 × 60 × 60) con
 *      int. ¿Es correcto? Repite el cálculo para que dé 3153600000.
 *   3. Muestra 1.0 / 3 con println y con printf("%.3f%n", …). Compara.
 */
