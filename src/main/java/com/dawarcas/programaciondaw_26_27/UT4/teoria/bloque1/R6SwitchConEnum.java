package com.dawarcas.programaciondaw_26_27.UT4.teoria.bloque1;

/**
 * UT4 · Bloque 1 · Estructuras condicionales
 * Recurso 6 · switch con tipos enumerados (enum)
 *
 * QUÉ VAS A APRENDER
 *   - Cómo se escribe un switch cuyo selector es un enum.
 *   - Por qué enum y switch encajan tan bien.
 *   - Ejemplos: días de la semana, estados de un semáforo y meses del año.
 *
 * LA IDEA CLAVE
 *   Un enum tiene un conjunto CERRADO de valores (UT3, bloque 4), y un switch
 *   elige qué hacer para cada valor concreto. Juntos hacen el código muy claro
 *   y seguro: el compilador solo deja escribir case con constantes del enum.
 *
 *   En cada case se escribe SOLO el nombre de la constante, sin el del enum:
 *       case LUNES:              (también se admite case Dia.LUNES: desde Java 21)
 *
 * @author José Manuel Martínez
 */
public class R6SwitchConEnum {

    // Los enum se declaran dentro de la clase y fuera del main.
    enum Dia { LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO, DOMINGO }

    enum Semaforo { VERDE, AMBAR, ROJO }

    enum Mes { ENERO, FEBRERO, MARZO, ABRIL, MAYO, JUNIO, JULIO, AGOSTO,
               SEPTIEMBRE, OCTUBRE, NOVIEMBRE, DICIEMBRE }

    public static void main(String[] args) {

        // =====================================================================
        // 1. switch CON UN enum: horario según el día
        // =====================================================================
        System.out.println("=== 1. Horario según el día (horario de ejemplo) ===");
        Dia hoy = Dia.MIERCOLES;
        switch (hoy) {
            case LUNES:
            case MIERCOLES:
                System.out.println(hoy + ": Programación de 8:15 a 10:05");
                break;
            case MARTES:
            case JUEVES:
                System.out.println(hoy + ": Programación de 10:35 a 12:25");
                break;
            case VIERNES:
                System.out.println(hoy + ": Programación de 12:25 a 14:15");
                break;
            case SABADO:
            case DOMINGO:
                System.out.println(hoy + ": ¡no hay clase!");
                break;
        }
        // Aquí no hace falta default: están todas las constantes del enum.
        System.out.println();

        // =====================================================================
        // 2. RECORRER TODOS LOS VALORES Y DECIDIR PARA CADA UNO
        //    values() devuelve todas las constantes (UT3); el switch decide.
        // =====================================================================
        System.out.println("=== 2. Laborables y festivos ===");
        for (Dia d : Dia.values()) {
            String tipo;
            switch (d) {
                case SABADO:
                case DOMINGO:
                    tipo = "festivo";
                    break;
                default:
                    tipo = "laborable";
                    break;
            }
            System.out.println(d + " → " + tipo);
        }
        System.out.println();

        // =====================================================================
        // 3. CAMBIAR DE ESTADO: el semáforo
        //    Un switch decide cuál es el estado siguiente al actual.
        // =====================================================================
        System.out.println("=== 3. Ciclo del semáforo ===");
        Semaforo luz = Semaforo.VERDE;
        for (int paso = 1; paso <= 4; paso++) {
            System.out.print("Paso " + paso + ": " + luz);
            switch (luz) {
                case VERDE:
                    System.out.println(" → se puede pasar");
                    luz = Semaforo.AMBAR;
                    break;
                case AMBAR:
                    System.out.println(" → precaución");
                    luz = Semaforo.ROJO;
                    break;
                case ROJO:
                    System.out.println(" → hay que parar");
                    luz = Semaforo.VERDE;
                    break;
            }
        }
        System.out.println();

        // =====================================================================
        // 4. DEL NÚMERO AL enum Y switch: días de cada mes (ejercicio 1.4)
        //    Mes.values()[numero - 1] convierte el número (1-12) en la constante.
        // =====================================================================
        System.out.println("=== 4. Días de cada mes ===");
        int numeroMes = 2;
        int anio = 2028;
        Mes mes = Mes.values()[numeroMes - 1];
        int dias;
        switch (mes) {
            case ABRIL:
            case JUNIO:
            case SEPTIEMBRE:
            case NOVIEMBRE:
                dias = 30;
                break;
            case FEBRERO:
                boolean bisiesto = (anio % 4 == 0 && anio % 100 != 0) || anio % 400 == 0;
                dias = bisiesto ? 29 : 28;
                break;
            default:          // el resto de meses
                dias = 31;
                break;
        }
        System.out.println(mes + " de " + anio + " tiene " + dias + " días");

        // =====================================================================
        // ERRORES FRECUENTES
        //   - Escribir una constante que no existe en el enum:
        //       case FESTIVO:   → error de compilación (no es un valor de Dia)
        //   - Comparar con un texto: case "LUNES": no compila con un enum.
        //   - Olvidar el break: como en cualquier switch, la ejecución continúa
        //     en el case siguiente (recurso R5SwitchClasico).
        // =====================================================================
    }
}

/*
 * PRUEBA TÚ
 *   1. Cambia hoy a SABADO y a VIERNES y ejecuta.
 *   2. Declara enum Talla { S, M, L, XL } y muestra el precio de una camiseta
 *      según la talla (las tallas L y XL cuestan 2 € más).
 *   3. Haz que el semáforo dé 6 pasos. ¿En qué color termina?
 *   4. Recorre Mes.values() y muestra cuántos días tiene cada mes en 2027.
 */
