/*
Realizar un programa que lea el número de alumnos que hay en una clase.
A continuación debe leer la nota de cada uno de ellos
en un examen y nos debe informar del número de suspensos y aprobados,
así como los porcentajes.
 */

import java.util.Scanner;

public class Ejercicio6 {


    private static final double ALUMNOS_CLASE = 5.0;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        double nota;
        int suspensos = 0;
        int aprobados = 0;


        for (int i = 0; i < ALUMNOS_CLASE; i++) {

            // 1. Pedir la nota
            System.out.println("Introduce la nota del alumno " + (i + 1) + " entre 0 y 10:");
            nota = scanner.nextFloat();

            // 2. Validación de la nota (bucle while de las imágenes)
            // La condición (nota > 10 || nota < 0) comprueba si está FUERA del rango [0, 10].
            while (nota > 10 || nota < 0) {
                System.out.println("La nota del alumno " + (i + 1) + " debe estar entre 0 y 10, por favor introduzca de nuevo:");
                nota = scanner.nextFloat();
            }

            // 3. Contabilizar Aprobados o Suspensos
            if (nota >= 5) { // NOTA: Asumimos que la nota mínima para aprobar es 5.0
                aprobados++;
            } else {
                suspensos++;
            }
        } // Fin del bucle for



        // 4. Mostrar el número de aprobados y suspensos
        System.out.println("\nResumen de la Clase:");
        System.out.println("aprobados = " + aprobados);
        System.out.println("suspensos = " + suspensos);

        // 5. Calcular y mostrar los porcentajes (manteniendo la lógica de las imágenes)

        // Se usa (double) para asegurar que la división es decimal (aunque ALUMNOS_CLASE ya es double)
        double porcentajeAprobados = ((double) aprobados / ALUMNOS_CLASE) * 100;
        System.out.println("porcentajeAprobados = " + porcentajeAprobados + "%");

        double porcentajeSuspensos = ((double) suspensos / ALUMNOS_CLASE) * 100;
        System.out.println("porcentajeSuspensos = " + porcentajeSuspensos + "%");
    }
}