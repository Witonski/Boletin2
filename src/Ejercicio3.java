
/*
Realizar un programa que solicite un número entero
y determine el número de cifras que tiene dicho número.
Ejemplo: Introduce un número: 124
El número 124 tiene 3 cifras
 */


import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num;
        int contador = 0;

        System.out.println("Introduce un número entero: ");
        num = sc.nextInt();

        int numOriginal = num;

        if (num == 0) {
            contador = 1;
        }
        do {
            if (num > 0) {
                num = num / 10;
                contador++;
            }
        }while (num > 0) ;


        System.out.println("El número " + numOriginal + " tiene " + contador + " cifras");


    }
}
