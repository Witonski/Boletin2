/*
Realizar un programa que solicite dos números enteros mayores que 0,
que calcule el máximo común divisor entre ellos mediante el algoritmo de Euclides
y que muestre por pantalla el resultado.El algoritmo de Euclides se explica a continuación con un ejemplo:
Supongamos que queremos calcular el m.c.d de 120 y 54
120 : 54 = 2 y resto 12
54 : 12 = 4 y resto 6
12: 6 = 2 y resto 0
El m.c.d. de 120 y 54 es 6

 */


import java.util.Scanner;


public class Ejercicio7 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un número entero mayor que 0: ");
        int num1 = sc.nextInt();

        System.out.println("Introduce otro número entero mayor que 0: ");
        int num2 = sc.nextInt();

        // 🚨 Se necesita una COPIA del num2 original para el algoritmo
        int a = num1;
        int b = num2;
        int resto; // Variable para almacenar el resto de la división

        // Bucle del Algoritmo de Euclides: se repite mientras el divisor (b) no sea 0
        while (b != 0) {

            // 1. Calcular el resto: resto = dividendo % divisor
            resto = a % b;

            // 2. Reasignar: el antiguo divisor (b) pasa a ser el nuevo dividendo (a)
            a = b;

            // 3. Reasignar: el resto pasa a ser el nuevo divisor (b)
            b = resto;
        }

        // Al finalizar el bucle, el m.c.d. es el último divisor que no fue cero,
        // que está almacenado en la variable 'a'.
        System.out.println("El m.c.d. de " + num1 + " y " + num2 + " es: " + a);

        sc.close();
    }
}