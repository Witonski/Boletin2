import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
/*
Realizar un programa que solicite dos números, base y exponente,
enteros positivos (incluido el 0), y que calcule la potencia
(base elevado a exponente) a través de productos. Si los datos
son incorrectos deberán volverse a solicitar.
 */
        Scanner sc = new Scanner(System.in);
        int base;
        int exponente;
        int producto = 1;

        do {
            System.out.println("Introduce la base: " );
            base = sc.nextInt();
        }while (base < 0);

        do {
            System.out.println("Introduce el exponente: " );
            exponente = sc.nextInt();
        }while (exponente < 0);

        for (int i = exponente; i > 0; i -- ) {
            producto *= base;
        }

        System.out.println("El producto es " + producto);

    }

}
