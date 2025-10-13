public class Ejercicio8 {

    /**
     * Realizar un programa que calcule las soluciones de una ecuación de segundo grado.
     * Deben pedirse los tres coeficientes A, B, C e informar de si la ecuación tiene dos soluciones,
     * una solución, o ninguna solución.
     * A*x2+ B*x+C= 0
     * @param a Coeficiente cuadrático
     * @param b Coeficiente lineal
     * @param c Término independiente
     * @param resultados Indica si se deben imprimir las soluciones
     * @return El número de soluciones reales encontradas (2, 1 o 0)
     */
    public static int ecuacionSegundoGrado(double a, double b, double c, boolean resultados) {

        // Calcular el discriminante: delta = b^2 - 4ac
        double raiz = (b * b) - 4 * a * c;

        // Caso 1: Dos soluciones reales distintas (raiz > 0)
        if (raiz > 0) {

            // Fórmula general: x = [-b ± sqrt(delta)] / (2a)
            double x1 = (-b + Math.sqrt(raiz)) / (2 * a);
            double x2 = (-b - Math.sqrt(raiz)) / (2 * a);

            if (resultados) {
                System.out.println("x1 = " + x1 + " y x2 = " + x2);
            }
            return 2; // Devuelve 2 soluciones

        }

        // Caso 2: Una única solución real (raiz == 0)
        else if (raiz == 0) {

            // Fórmula simplificada: x = -b / (2a)
            double x3 = -b / (2 * a);

            if (resultados) {
                System.out.println("x = " + x3); // 🚨 Corrección: se cambió x3 por x en el texto original.
            }
            return 1; // Devuelve 1 solución

        }

        // Caso 3: Ninguna solución real (raiz < 0)
        else {

            if (resultados) {
                System.out.println("No tiene soluciones reales.");
            }
            return 0; // Devuelve 0 soluciones
        }
    }
}