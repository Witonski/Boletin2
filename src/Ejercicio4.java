/*
Se desea realizar un programa  que implemente un juego que consiste en acertar un número secreto. El ordenador deberá generar aleatoriamente
un número secreto entre 1 y 100 y el jugador tratará de acertarlo.  Cada vez que el jugador introduzca un número, se comprobará si es el número secreto,
en cuyo caso termina el juego. Si no lo es, se informará que el número introducido es mayor o menor que el número secreto. El programa termina cuando
acierta el número (gana) o cuando agota el número de intentos ( en nuestro caso 5) sin acertar el número , en cuyo caso pierde. Si es número no estuviese
en el rango de 1-100, debe mostrar un mensaje “El numero debe estar entre 1 y 100” y  también debe contarse como un fallo. NOTA: Se proporciona la forma de
crear un número secreto en Java
 */

import java.util.Scanner;

public class Ejercicio4 {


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

/*
Segunda opción del código de diferente alumno corregido por la IA.

import java.util.Random; // (Asumimos que no usa Math.random() + 1 en la versión final)

public class Ejercicio4 {

    // 🚨 Definir la constante de intentos. Se infiere del código original (MAX_INTENTOS)
    public static final int MAX_INTENTOS = 5;

    public static void main(String[] args) {

        // 1. GENERACIÓN DEL NÚMERO SECRETO
        // La variable 'random' almacena el número secreto entre 1 y 100.
        // ASUMIMOS que se usa el método Math.random() o similar para generar el secreto.
        // (int) (Math.random() * 100) + 1;
        int random = 55; // Reemplazar con el generador aleatorio real o el método de la aplicación

        int n1 = 0; // Almacena la entrada del usuario. Se inicializa a un valor fuera de rango.
        int error = 0; // Esta variable cuenta los intentos (fallos).

        // Bucle principal: El juego debe repetirse hasta que se gane o se agoten los intentos.
        // Se inicializa un 'do' solo para la primera lectura.

        System.out.println("Introduce un número entre 1 y 100: ");

        // El bucle de juego principal (corrección lógica)
        while (n1 != random && error < MAX_INTENTOS) {

            // 🚨 Reemplazamos la lectura de MiEntradaSalida por un simple Scanner para hacer el código funcional.
            // Si usa MiEntradaSalida, debe ser: n1 = MiEntradaSalida.leerEnteroPositivo("...");
            java.util.Scanner sc = new java.util.Scanner(System.in);
            n1 = sc.nextInt();

            // 2. VALIDACIÓN DE RANGO (El requisito del ejercicio)
            if (n1 < 1 || n1 > 100) {
                System.out.println("El numero debe estar entre 1 y 100.");
                error++; // Contabiliza como fallo
            }

            // 3. COMPROBACIÓN DEL NÚMERO
            else {
                if (random == n1) {
                    System.out.println("Has acertado. ¡Felicidades!");
                    break; // Salir del bucle al acertar
                } else if (random > n1) {
                    System.out.println("El número secreto es mas grande.");
                } else { // random < n1
                    System.out.println("El número secreto es mas pequeño.");
                }
                error++; // Solo cuenta como fallo si el número es válido pero incorrecto
            }
        } // Fin del while

        // 4. RESULTADO FINAL
        if (n1 == random) {
            // Ya se mostró el mensaje de "Felicidades" dentro del bucle
        } else if (error >= MAX_INTENTOS) {
            System.out.println("Has fallado. Intentalo de nuevo. El numero secreto era " + random);
        }
    }
}

 */