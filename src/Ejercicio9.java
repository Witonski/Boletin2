/*
Realizar un programa que muestre todas las tablas de multiplicar (del 1 al 10).
Tabla del 0
0 x 0=0
….
0x10=10

Tabla del 1
1 x 0=0
….
1x10=10
 */


public class Ejercicio9 {

    public static void main(String[] args) {

        // Bucle exterior: Controla la 'Tabla del' número (i)
        for (int i = 0; i <= 10; i++) {

            // Imprime una línea en blanco para separar las tablas
            System.out.println();

            // Título de la tabla actual
            System.out.println("Tabla del " + i);

            // Bucle interior: Controla la multiplicación (j)
            for (int j = 0; j <= 10; j++) {

                // Imprime el resultado de la multiplicación: j * i
                // j (multiplicando) x i (tabla) = resultado
                System.out.println(j + " x " + i + " = " + (j * i));

            }

        }
    }
}
