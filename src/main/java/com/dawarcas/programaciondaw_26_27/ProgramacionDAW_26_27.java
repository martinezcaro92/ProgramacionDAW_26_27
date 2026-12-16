package com.dawarcas.programaciondaw_26_27;

/**
 * Clase principal del proyecto · «Hola mundo»
 *
 * OBJETIVO
 *   Es el primer programa que se ejecuta en el proyecto de NetBeans. Sirve para
 *   comprobar que el JDK y NetBeans están bien instalados y para reconocer la
 *   estructura mínima de cualquier programa Java: una clase y su método main.
 *
 * QUÉ SE PRACTICA
 *   - La declaración de una clase: el fichero debe llamarse igual que la clase
 *     pública (ProgramacionDAW_26_27.java).
 *   - El método main, que es el punto de entrada: la JVM empieza a ejecutar por él.
 *   - La salida por consola con System.out.println.
 *
 * SALIDA ESPERADA
 *   Hello World!
 *
 * @author José Manuel Martínez
 */
// La línea siguiente define una CLASE con el nombre "ProgramacionDAW_26_27".
// Todo el código de Java vive dentro de una clase.
public class ProgramacionDAW_26_27 {

    // La siguiente línea define un MÉTODO con el nombre "main".
    // El método main es muy especial en Java: es el punto de entrada del programa.
    // Su cabecera siempre es la misma: public static void main(String[] args)
    public static void main(String[] args) {
        // System.out.println() imprime en la consola el texto que hay entre las
        // comillas dobles "" y después salta de línea.
        System.out.println("Hello World!");
    }
}
