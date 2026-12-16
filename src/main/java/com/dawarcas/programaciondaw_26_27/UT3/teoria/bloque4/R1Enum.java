package com.dawarcas.programaciondaw_26_27.UT3.teoria.bloque4;

import java.util.Arrays;

/**
 * UT3 · Bloque 4 · Enum, List y ArrayList
 * Recurso 1 · Tipos enumerados (enum)
 *
 * QUÉ VAS A APRENDER
 *   - Qué es un enum y cuándo conviene usarlo.
 *   - Cómo se declara y dónde.
 *   - Sus métodos: values(), ordinal(), name(), valueOf() y compareTo().
 *   - Cómo se comparan y cómo se recorren.
 *
 * LA IDEA CLAVE
 *   Un enum es un tipo de dato con un conjunto CERRADO de valores posibles,
 *   cada uno con nombre: los días de la semana, las tallas de ropa, los
 *   estados de un pedido… Una variable de tipo Talla solo puede valer una de
 *   las tallas declaradas: es imposible guardar un valor que no exista.
 *
 *   ¿Por qué no usar un String o un int?
 *     String talla = "Mediana";   ¿"M", "m", "mediana"? Cualquier texto vale,
 *                                  también uno mal escrito.
 *     int talla = 3;              ¿Qué significa 3?
 *     Talla talla = Talla.M;      Solo admite las tallas declaradas, y el
 *                                  compilador detecta los errores de escritura.
 *
 * MÉTODOS
 *   Talla.values()       array con todas las constantes, en el orden declarado
 *   t.ordinal()          posición de la constante (empieza en 0)
 *   t.name()             nombre de la constante como String ("M")
 *   Talla.valueOf("M")   constante cuyo nombre es ese texto (exacto)
 *   t.compareTo(otra)    diferencia de posiciones (negativo si t va antes)
 *
 * @author José Manuel Martínez
 */
public class R1Enum {

    // =========================================================================
    // DECLARACIÓN: dentro de la clase y fuera de los métodos (también puede ir
    // en su propio fichero, Talla.java, si se usa desde varias clases).
    // Las constantes van en MAYÚSCULAS, separadas por comas.
    // =========================================================================
    enum Talla { XS, S, M, L, XL }

    enum EstadoPedido { PENDIENTE, PAGADO, ENVIADO, ENTREGADO }

    public static void main(String[] args) {

        // =====================================================================
        // 1. USAR UN ENUM COMO TIPO DE UNA VARIABLE
        //    Las constantes se escriben con el nombre del enum delante.
        // =====================================================================
        System.out.println("=== 1. Variables de tipo enum ===");
        Talla miTalla = Talla.M;
        EstadoPedido estado = EstadoPedido.PENDIENTE;
        System.out.println("Mi talla: " + miTalla);        // println muestra el nombre
        System.out.println("Estado del pedido: " + estado);
        estado = EstadoPedido.ENVIADO;                       // cambia a otra constante
        System.out.println("Nuevo estado: " + estado);
        // Talla rara = Talla.XXL;   → cannot find symbol (XXL no existe)
        System.out.println();

        // =====================================================================
        // 2. values(): TODAS LAS CONSTANTES EN UN ARRAY
        // =====================================================================
        System.out.println("=== 2. values() ===");
        Talla[] tallas = Talla.values();
        System.out.println("Tallas: " + Arrays.toString(tallas));
        System.out.println("Número de tallas: " + tallas.length);
        // Se recorre con for-each como cualquier array.
        for (Talla t : Talla.values()) {
            System.out.print(t + " ");
        }
        System.out.println();
        System.out.println();

        // =====================================================================
        // 3. ordinal() Y name()
        // =====================================================================
        System.out.println("=== 3. ordinal() y name() ===");
        for (Talla t : Talla.values()) {
            System.out.println(t.ordinal() + ": " + t.name());
        }
        // Con ordinal() y values() se obtiene la constante siguiente:
        Talla siguiente = Talla.values()[miTalla.ordinal() + 1];
        System.out.println("La talla siguiente a " + miTalla + " es " + siguiente);
        // name() devuelve un String: se le pueden aplicar sus métodos.
        System.out.println("En minúsculas: " + miTalla.name().toLowerCase());
        System.out.println();

        // =====================================================================
        // 4. valueOf(): DE TEXTO A CONSTANTE
        //    El texto tiene que coincidir EXACTAMENTE con el nombre (mayúsculas
        //    incluidas). Si no existe, el programa se detiene con
        //      IllegalArgumentException: No enum constant …Talla.m
        // =====================================================================
        System.out.println("=== 4. valueOf() ===");
        Talla desdeTexto = Talla.valueOf("L");
        System.out.println("Talla.valueOf(\"L\") = " + desdeTexto + " (posición " + desdeTexto.ordinal() + ")");
        // Truco: pasar el texto a mayúsculas antes, por si el usuario escribe «xl».
        Talla desdeUsuario = Talla.valueOf("xl".toUpperCase());
        System.out.println("Talla.valueOf(\"xl\".toUpperCase()) = " + desdeUsuario);
        // Talla error = Talla.valueOf("m");   → IllegalArgumentException
        System.out.println();

        // =====================================================================
        // 5. COMPARAR
        //    Cada constante existe una sola vez, así que se pueden comparar con ==
        //    (también funciona equals). compareTo compara por posición.
        // =====================================================================
        System.out.println("=== 5. Comparar ===");
        Talla otra = Talla.M;
        System.out.println("miTalla == Talla.M: " + (miTalla == otra));                   // true
        System.out.println("M.compareTo(XL) = " + Talla.M.compareTo(Talla.XL));          // -2: M va 2 antes
        System.out.println("XL.compareTo(S) = " + Talla.XL.compareTo(Talla.S));          // 3: XL va 3 después
        System.out.println();

        // =====================================================================
        // 6. ARRAYS DE ENUM
        //    Un enum es un tipo como cualquier otro: puede haber arrays (y listas)
        //    de constantes. Las casillas sin asignar valen null.
        // =====================================================================
        System.out.println("=== 6. Arrays de enum ===");
        EstadoPedido[] pedidos = new EstadoPedido[4];
        pedidos[0] = EstadoPedido.PAGADO;
        pedidos[1] = EstadoPedido.ENTREGADO;
        pedidos[3] = EstadoPedido.PAGADO;
        System.out.println("Pedidos: " + Arrays.toString(pedidos));

        // Un enum también sirve como índice de un array gracias a ordinal():
        // aquí se cuentan los pedidos de cada estado.
        int[] cuantos = new int[EstadoPedido.values().length];
        cuantos[EstadoPedido.PAGADO.ordinal()] += 2;
        cuantos[EstadoPedido.ENTREGADO.ordinal()] += 1;
        for (EstadoPedido e : EstadoPedido.values()) {
            System.out.println(e + ": " + cuantos[e.ordinal()]);
        }

        // MÁS ADELANTE
        //   - En la UT4 usarás los enum con switch: case PAGADO -> …
        //   - En la UT5 verás que un enum puede tener atributos y métodos propios,
        //     por ejemplo, que cada Talla guarde su medida en centímetros.
    }
}

/*
 * PRUEBA TÚ
 *   1. Declara enum Dia con los 7 días y muestra cuántos días hay y la
 *      posición de VIERNES.
 *   2. Obtén el día siguiente a DOMINGO con values() y ordinal(). ¿Qué error
 *      aparece? Arréglalo usando el resto: (ordinal() + 1) % values().length.
 *   3. Convierte el texto "sabado" en la constante SABADO con valueOf.
 *   4. ¿Qué devuelve Dia.LUNES.compareTo(Dia.LUNES)? ¿Por qué?
 */
