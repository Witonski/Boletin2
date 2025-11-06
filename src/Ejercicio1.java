import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {
/*
Realizar un programa que solicite 3 números cualesquiera
y los muestre por pantalla ordenados de menor a mayor.
 */
        Scanner scanner = new Scanner(System.in);


        System.out.print("Introduce el primer número: ");
        int num1 = scanner.nextInt();

        System.out.print("Introduce el segundo número: ");
        int num2 = scanner.nextInt();

        System.out.print("Introduce el tercer número: ");
        int num3 = scanner.nextInt();

        System.out.print("Los números ordenados de menor a mayor son: ");


        if (num1 <= num2 && num1 <= num3) {

            System.out.print(num1 + ", ");

            if (num2 < num3) {
                System.out.print(num2 + ", " + num3);

            } else {
                System.out.print(num3 + ", " + num2);
            }
        } else if (num2 <= num1 && num2 <= num3) {

            System.out.print(num2 + ", ");
            if (num1 <= num3) {

                System.out.print(num1 + ", " + num3);
            } else {
                // El orden es: num2, num3, num1
                System.out.print(num3 + ", " + num1);
            }
        } else {
            // num3 es el más pequeño
            System.out.print(num3 + ", ");
            if (num1 <= num2) {
                // El orden es: num3, num1, num2
                System.out.print(num1 + ", " + num2);
            } else {
                // El orden es: num3, num2, num1



                System.out.print(num2 + ", " + num1);

            }
        }
    }
}