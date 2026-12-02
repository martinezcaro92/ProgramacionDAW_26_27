package es.iesramonarcas.ut3.examen;

/**
 * Ejercicio 1 · Municipios del Valle del Guadalentín (1 punto).
 *
 * <p>Tipo enumerado con los municipios del Valle del Guadalentín: índice de la
 * posición de Totana y recorrido con for-each del array que devuelve values().</p>
 *
 * @author José Manuel Martínez
 */
public class Ejercicio1 {

    // Apartado a) (0,25 puntos)
    // Tipo enumerado con las constantes en mayúsculas y en el orden del enunciado.
    // Los nombres compuestos se separan con guion bajo.
    enum Ciudad {
        LORCA, TOTANA, ALHAMA_DE_MURCIA, PUERTO_LUMBRERAS
    }

    public static void main(String[] args) {

        // Apartado b) (0,25 puntos)
        // ordinal() devuelve la posición de la constante empezando en 0.
        // Salida: Índice de TOTANA: 1
        System.out.println("Índice de TOTANA: " + Ciudad.TOTANA.ordinal());

        // Apartado c) (0,5 puntos)
        // values() devuelve un array unidimensional con todas las constantes.
        // La numeración empieza en 1, por eso se suma 1 a ordinal().
        // name() devuelve el nombre tal y como se declaró (en mayúsculas).
        // Salida:
        //   1. LORCA
        //   2. TOTANA
        //   3. ALHAMA_DE_MURCIA
        //   4. PUERTO_LUMBRERAS
        Ciudad[] ciudades = Ciudad.values();
        for (Ciudad c : ciudades) {
            System.out.println((c.ordinal() + 1) + ". " + c.name());
        }
    }
}
