package es.iesramonarcas.ut3.examen;

/**
 * Ejercicio 4 · Asignaciones, incremento y conversiones de tipo (1,5 puntos).
 *
 * <p>Cada apartado es independiente: todos parten de los valores iniciales
 * z = 7 y t = 8.875. Por eso cada apartado declara sus propias variables
 * dentro de un bloque { }.</p>
 *
 * @author José Manuel Martínez
 */
public class Ejercicio4 {

    public static void main(String[] args) {

        // Apartado a) (0,25 puntos)
        // Conversión implícita (ampliación) de int a double.
        // Resultado: t = 7.0
        {
            int z = 7;
            double t = 8.875;
            t = z;
            System.out.println("a) t = " + t);
        }

        // Apartado b) (0,25 puntos)
        // Incremento en una unidad.
        // Resultado: z = 8
        {
            int z = 7;
            z++;
            System.out.println("b) z = " + z);
        }

        // Apartado c) (0,5 puntos)
        // Casting explícito de double a int: trunca la parte decimal, no redondea.
        // Resultado: z = 8
        {
            int z = 7;
            double t = 8.875;
            z = (int) t;
            System.out.println("c) z = " + z);
        }

        // Apartado d) (0,5 puntos)
        // byte va de -128 a 127. 200 no cabe y se conservan sus 8 bits menos significativos:
        // 200 - 256 = -56.
        // Resultado: ww = -56
        {
            byte ww = (byte) 200;
            System.out.println("d) ww = " + ww);
        }
    }
}
