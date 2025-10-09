import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
/*
Realizar un programa que solicite un número entero
y determine el número de cifras que tiene dicho número.
Ejemplo: Introduce un número: 124
El número 124 tiene 3 cifras
 */

        Scanner sc = new Scanner(System.in);
        int numero;
        int cont = 0;

        System.out.println("Introduce un número: ");
        numero = sc.nextInt();

        for (int i = 1; i <= numero; ) {
            i = i * 10;
            cont++;
        }
        System.out.println("En " + numero + " su numero de caracteres es " + cont);
    }
}