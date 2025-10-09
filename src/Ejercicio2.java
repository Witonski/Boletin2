import java.util.Scanner;

public class Ejercicio2
{
    public static void main(String[] args) {
/*
Realizar un programa que solicite dos números, base y exponente,
enteros positivos (incluido el 0), y que calcule la potencia (base elevado a exponente)
a través de productos. Si los datos son incorrectos deberán volverse a solicitar.
 */
        Scanner sc = new Scanner(System.in);
        int base;
        int exponente;
        int resultado = 1;

        do {
            System.out.println("Introduce un número entero positivo (base): ");
            base = sc.nextInt();

        }while (base < 0);

        do {
            System.out.println("Introduce un número entero positivo (exponente): ");
            exponente = sc.nextInt();

        }while (exponente < 0);

        for (int i = exponente; i > 0; i--) {
            resultado *= base;
            System.out.println("El resultado es: " + resultado);
        }

    }
}