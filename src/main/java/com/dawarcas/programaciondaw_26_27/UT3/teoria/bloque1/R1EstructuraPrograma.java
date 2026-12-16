// (1) PAQUETE. Siempre es la primera línea de código del fichero.
//     Indica la carpeta en la que está la clase, con puntos en lugar de barras:
//     src/main/java/com/dawarcas/programaciondaw_26_27/UT3/teoria/bloque1
package com.dawarcas.programaciondaw_26_27.UT3.teoria.bloque1;

// (2) IMPORTACIONES. Van después del package y antes de la clase.
//     Permiten usar clases de otros paquetes por su nombre corto.
//     Las clases de java.lang (String, System, Math…) no necesitan import.
import java.time.LocalDate;

/**
 * (3) COMENTARIO DE DOCUMENTACIÓN (Javadoc). Describe la clase que viene debajo.
 *
 * UT3 · Bloque 1 · Mi primer programa en Java
 * Recurso 1 · Partes principales de un fichero .java
 *
 * QUÉ VAS A APRENDER
 *   - Las partes de un fichero .java y el orden en el que van.
 *   - Las reglas que siempre se cumplen: nombre del fichero, llaves, punto y coma.
 *   - Las convenciones de nombres de Java.
 *   - Qué ocurre desde que escribes el código hasta que se ejecuta.
 *
 * CÓMO USARLO
 *   Lee el fichero de arriba abajo: cada parte está numerada del (1) al (7).
 *   Después ejecútalo con Mayús + F6 y compara la salida con el código.
 *
 * @author José Manuel Martínez
 */
// (4) DECLARACIÓN DE LA CLASE.
//     - Un fichero .java puede tener una sola clase public.
//     - El fichero se tiene que llamar EXACTAMENTE igual que esa clase:
//       R1EstructuraPrograma.java (mayúsculas incluidas).
//     - Todo lo que hay entre la llave { de esta línea y la última } del fichero
//       pertenece a la clase.
public class R1EstructuraPrograma {

    // (5) MÉTODO main. Es el punto de entrada: la máquina virtual de Java (JVM)
    //     empieza a ejecutar el programa por aquí. Su cabecera es siempre igual:
    //       public  → se puede llamar desde fuera de la clase (la JVM lo necesita)
    //       static  → se ejecuta sin crear objetos (lo verás en la UT5)
    //       void    → no devuelve ningún valor
    //       main    → nombre obligatorio
    //       String[] args → datos que se pueden pasar al programa al ejecutarlo
    public static void main(String[] args) {

        // (6) SENTENCIAS. Cada orden termina en punto y coma (;).
        //     Se ejecutan una detrás de otra, de arriba abajo.
        System.out.println("=== Partes de un fichero .java ===");
        System.out.println("1. package   → carpeta donde está la clase");
        System.out.println("2. import    → clases de otros paquetes que se usan");
        System.out.println("3. Javadoc   → documentación de la clase");
        System.out.println("4. class     → la clase, con el mismo nombre que el fichero");
        System.out.println("5. main      → punto de entrada del programa");
        System.out.println("6. sentencias→ órdenes que terminan en ;");
        System.out.println();

        // Una sentencia que usa la clase importada en la parte (2).
        LocalDate inicioCurso = LocalDate.of(2026, 9, 15);
        System.out.println("Inicio de curso: " + inicioCurso);
        System.out.println();

        // (7) BLOQUES. Las llaves { } agrupan sentencias. Cada llave que se abre
        //     debe cerrarse. Sangrar (indentar) el código dentro de cada bloque no
        //     es obligatorio, pero hace que se vea a simple vista dónde empieza y
        //     dónde acaba cada uno. En NetBeans: Alt + Mayús + F lo formatea solo.
        {
            System.out.println("Esta línea está dentro de un bloque { }");
        }
        System.out.println();

        // CONVENCIONES DE NOMBRES (no son obligatorias, pero todo el mundo las sigue)
        //   Clases               → PascalCase:  MiPrimerPrograma, FichaAlumno
        //   Variables y métodos  → camelCase:   notaMedia, calcularMedia()
        //   Constantes           → MAYÚSCULAS:  IVA, NOTA_MAXIMA
        //   Paquetes             → minúsculas:  com.dawarcas.programaciondaw_26_27
        //                          (en este proyecto, las carpetas UT1, UT3… van en
        //                          mayúsculas para localizarlas mejor)
        // Java distingue mayúsculas y minúsculas: nota, Nota y NOTA son tres
        // nombres distintos, y system no es lo mismo que System.
        int notaMedia = 7;
        System.out.println("Variable en camelCase: notaMedia = " + notaMedia);
        System.out.println();

        // DEL CÓDIGO A LA EJECUCIÓN
        //   1. Escribes el código fuente en R1EstructuraPrograma.java.
        //   2. El compilador (javac) lo traduce a bytecode: R1EstructuraPrograma.class.
        //   3. La JVM (java) ejecuta el bytecode en cualquier sistema operativo.
        //   NetBeans hace los pasos 2 y 3 por ti al pulsar Mayús + F6.
        //   Desde la terminal:  javac Hola.java   y después   java Hola
        //   O en un solo paso, sin generar el .class:   java Hola.java
        System.out.println("Código fuente (.java) → javac → bytecode (.class) → JVM");
    }
}

/*
 * PRUEBA TÚ
 *   1. Cambia el nombre de la clase a Estructura sin cambiar el del fichero.
 *      ¿Qué error aparece? Deshaz el cambio.
 *   2. Borra el import de LocalDate. ¿En qué línea marca el error NetBeans?
 *   3. Borra el punto y coma de cualquier println y lee el mensaje de error.
 *   4. Escribe una sentencia que muestre tu nombre usando una variable en camelCase.
 */
