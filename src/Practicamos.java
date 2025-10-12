import java.util.Scanner;

public class Practicamos {


    public static final int MAX_INTENTOS = 5; // Define una constante final llamada MAX_INTENTOS la cual establece el límite de intentos del jugador

    public static void main(String[] args) { // El metodo principal donde comienza la ejecución del programa.


        int aleatorio = (int) (Math.random() * 100) + 1; // Genera el número secreto. Crea un número entero aleatorio entre 1 y 100 (incluidos).

        Scanner sc = new Scanner(System.in);
        int intentos = 0; // Inicializa el contador de intentos en cero.
        boolean acertado = false; // Variable de bandera que indica si el jugador ha acertado. Inicialmente es falsa.
        int a; // Declara la variable a que guardará el número introducido por el usuario en cada intento.

        System.out.println("Elige un número entre el 1 al 100");


        while (intentos < MAX_INTENTOS && !acertado) {


            System.out.println("\nIntento " + (intentos + 1) + ":"); // Pide el número al usuario, mostrando el número de intento actual
            a = sc.nextInt(); // Lee el número que el usuario introduce por consola y lo guarda en la variable a.


            if (a < 1 || a > 100) {
                System.out.println("ERROR: El número debe estar entre 1 y 100. ¡Se cuenta como fallo!");
            }


            else {
                if (a == aleatorio) {
                    System.out.println("¡HAS ACERTADO! EL NÚMERO SECRETO ES: " + aleatorio);
                    acertado = true;
                } else if (a < aleatorio) {
                    System.out.println("El número " + a + " es MENOR que el secreto.");
                } else {
                    System.out.println("El número " + a + " es MAYOR que el secreto.");
                }
            }


            intentos++;  // Incrementa el contador de intentos en 1. Esta línea se ejecuta después de cada interacción del usuario,
            // incluso si introdujo un número inválido, por lo que la entrada inválida cuenta como un fallo.
        }


        if (!acertado) {
            System.out.println("\n¡HAS PERDIDO! Has agotado los " + MAX_INTENTOS + " intentos.");
            System.out.println("El número secreto era: " + aleatorio);
        }


    }
}