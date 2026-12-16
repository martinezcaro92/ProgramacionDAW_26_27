package com.dawarcas.programaciondaw_26_27.UT4.teoria.bloque0;

// Scanner no está en java.lang: hay que importarlo.
import java.util.Scanner;

/**
 * UT4 · Bloque 0 · Entrada de datos por teclado
 * Recurso 1 · Leer datos con Scanner
 *
 * ESTE PROGRAMA PIDE DATOS: escríbelos en la ventana Output y pulsa Intro.
 *
 * QUÉ VAS A APRENDER
 *   - Cómo crear un Scanner para leer del teclado.
 *   - Qué método usar según el tipo de dato que se quiere leer.
 *   - La diferencia entre next() y nextLine().
 *   - Por qué en un ordenador en español los decimales se escriben con coma.
 *   - Qué pasa si el usuario escribe algo que no es lo esperado.
 *
 * LOS PASOS
 *   1. import java.util.Scanner;                   (antes de la clase)
 *   2. Scanner sc = new Scanner(System.in);        (una sola vez, al principio)
 *   3. System.out.print("Edad: ");                 (decir al usuario qué escribir)
 *   4. int edad = sc.nextInt();                    (leer y guardar el dato)
 *
 * MÉTODOS DE Scanner
 *   nextInt()       lee un int              nextDouble()   lee un double
 *   nextLong()      lee un long             nextBoolean()  lee true o false
 *   next()          lee UNA palabra (hasta el primer espacio)
 *   nextLine()      lee la LÍNEA completa (con espacios) hasta el Intro
 *   No existe nextChar(): se lee una palabra y se toma su primer carácter
 *   con next().charAt(0).
 *
 * EJEMPLO DE EJECUCIÓN (lo que escribe el usuario va después de los dos puntos)
 *   Edad: 19
 *   Nota media (con coma): 7,5
 *   Nombre (una palabra): Lucía
 *   Grupo (una letra): A
 *   ¿Es repetidor? (true/false): false
 *   Dirección completa: Calle Mayor 5
 *   …
 *
 * @author José Manuel Martínez
 */
public class R1Scanner {

    public static void main(String[] args) {

        // =====================================================================
        // 1. CREAR EL Scanner
        //    System.in es la entrada estándar: el teclado.
        //    Se crea UNA sola vez y se usa para todas las lecturas.
        // =====================================================================
        Scanner sc = new Scanner(System.in);

        // =====================================================================
        // 2. LEER NÚMEROS
        //    Siempre se muestra antes un mensaje con print (no println) para que
        //    el usuario escriba en la misma línea.
        // =====================================================================
        System.out.print("Edad: ");
        int edad = sc.nextInt();

        // ¡IMPORTANTE! nextDouble usa la configuración del sistema. En un
        // ordenador en español, el decimal se escribe con COMA: 7,5.
        // Si escribes 7.5, el programa se detiene con InputMismatchException.
        System.out.print("Nota media (con coma): ");
        double nota = sc.nextDouble();

        // =====================================================================
        // 3. LEER TEXTO Y OTROS TIPOS
        // =====================================================================
        // next() lee una sola palabra: se detiene en el primer espacio.
        System.out.print("Nombre (una palabra): ");
        String nombre = sc.next();

        // Un char: se lee una palabra y se toma su primer carácter.
        System.out.print("Grupo (una letra): ");
        char grupo = sc.next().charAt(0);

        System.out.print("¿Es repetidor? (true/false): ");
        boolean repetidor = sc.nextBoolean();

        // nextLine() lee la línea completa, con espacios.
        // OJO: tras un nextInt, nextDouble, next… queda pendiente el Intro.
        // Este nextLine() «vacío» se lo come. Lo explica el recurso
        // R2SaltoDeLineaPendiente; prueba a quitarlo y verás qué pasa.
        sc.nextLine();
        System.out.print("Dirección completa: ");
        String direccion = sc.nextLine();

        // =====================================================================
        // 4. USAR LOS DATOS LEÍDOS
        // =====================================================================
        System.out.println();
        System.out.println("=== Datos leídos ===");
        System.out.println("Nombre: " + nombre + " · Edad: " + edad + " · Grupo: " + grupo);
        System.out.printf("Nota media: %.2f · Repetidor: %b%n", nota, repetidor);
        System.out.println("Dirección: " + direccion);
        System.out.println("El año que viene tendrá " + (edad + 1) + " años");

        // =====================================================================
        // 5. CERRAR EL Scanner
        //    Al terminar de leer se puede cerrar para liberar el recurso.
        //    Después de cerrarlo ya no se puede leer más del teclado.
        // =====================================================================
        sc.close();

        // =====================================================================
        // ERRORES FRECUENTES
        //   - Olvidar el import            → cannot find symbol (class Scanner)
        //   - Escribir un texto cuando se espera un número, o 7.5 en lugar de 7,5
        //                                  → InputMismatchException (en ejecución)
        //   - Guardar nextLine() en un int: int n = sc.nextLine();
        //                                  → incompatible types: String cannot be converted to int
        //   - Leer un número y después una línea sin «comerse» el Intro
        //                                  → la línea se lee vacía (R2SaltoDeLineaPendiente)
        //   - Crear un Scanner nuevo antes de cada lectura: no hace falta.
        // =====================================================================
    }
}

/*
 * PRUEBA TÚ
 *   1. Ejecútalo y escribe 7.5 (con punto) en la nota. Lee el error.
 *   2. Escribe «Lucía García» en el nombre. ¿Qué guarda next()? ¿Dónde acaba
 *      el «García»? (Pista: lo lee la siguiente instrucción.)
 *   3. Haz un programa que pida el precio y las unidades de un producto y
 *      muestre el total con IVA y 2 decimales.
 *   4. Pide el nombre completo con nextLine() y muestra cuántos caracteres tiene.
 */
