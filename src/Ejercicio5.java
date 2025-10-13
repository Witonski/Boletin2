import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
/*
Realizar un programa que solicite un número e informe de si es o no primo.
Un número es primo si entre sus divisores solo está él mismo y el número 1.
*/

        Scanner sc = new Scanner(System.in);
        int numero;

        System.out.println("Introduce un número: ");
        numero = sc.nextInt();
        boolean numPrimo = true;

        if (numero <= 1) {
            numPrimo = false;

        }else{
            for (int i = 2; i <= numero / 2 && numPrimo; i++) {
                if (numero % i == 0) {
                    numPrimo = false;
                }
            }
        }
        if (numPrimo) {
            System.out.println(numero + " es primo. ");
        }else {
            System.out.println(numero + " no es primo. ");
        }

    }
}