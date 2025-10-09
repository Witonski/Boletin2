import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
/*
Realizar un programa que solicite un número e informe de si es o no primo.
Un número es primo si entre sus divisores sólo está él mismo y el número 1.
*/

        Scanner sc = new Scanner(System.in);
        int numero;

        System.out.println("Introduce un múmero: ");
        numero = sc.nextInt();
        boolean esPrimo = true;

        if (numero <= 1) {
            esPrimo = false;

        }else{
            for (int i = 2; i <= numero / 2 && esPrimo; i++) {
                if (numero % i == 0) {
                    esPrimo = false;
                }
            }
        }
        if (esPrimo) {
            System.out.println(numero + " es primo. ");
        }else {
            System.out.println(numero + " no es primo. ");
        }

    }
}