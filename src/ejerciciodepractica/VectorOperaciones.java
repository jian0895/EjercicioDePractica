package ejerciciodepractica;

import java.util.Scanner;

public class VectorOperaciones {

    public static int[] llenarVector(Scanner sc) {

        int[] vector = new int[15];

        for (int i = 0; i < vector.length; i++) {
            int numero;
            do {
                System.out.print("Ingrese un número entre 10 y 100: ");
                numero = sc.nextInt();

                if (numero < 10 || numero > 100) {
                    System.out.println("Número fuera del rango, intente nuevamente.");
                }
            } 
            while (numero < 10 || numero > 100);
  
            vector[i] = numero;
        }
        return vector;
    }

    public static void mostrarVector(int[] vector) {
        System.out.println("\nVector lleno:");
        for (int n : vector) {
            System.out.print(n + " ");
        }
        System.out.println();
    }

    public static void buscarNumero(int[] vector, Scanner sc) {

        System.out.print("\nIngrese un número a buscar: ");
        int buscado = sc.nextInt();
        boolean encontrado = false;

        for (int i = 0; i < vector.length; i++) {
            if (vector[i] == buscado) {
                System.out.println("Número encontrado en la posición: " + i);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("El número no está en el vector.");
        }
    }

    public static void mostrarMayorYMenor(int[] vector) {

        int mayor = vector[0];
        int menor = vector[0];

        for (int n : vector) {
            if (n > mayor) mayor = n;
            if (n < menor) menor = n;
        }

        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);
    }

    public static void mostrarMultiplos(int[] vector, Scanner sc) {

        System.out.print("\nIngrese un número X: ");
        int x = sc.nextInt();
        boolean hayMultiplos = false;

        System.out.print("Múltiplos de " + x + ": ");
        for (int n : vector) {
            if (n % x == 0) {
                System.out.print(n + " ");
                hayMultiplos = true;
            }
        }

        if (!hayMultiplos) {
            System.out.print("No hay múltiplos de " + x);
        }
        System.out.println();
    }

    public static void mostrarSuma(int[] vector) {

        int suma = 0;
        for (int n : vector) {
            suma += n;
        }

        System.out.println("Suma total de los valores: " + suma);
    }

    public static void mostrarMayoresAlPromedio(int[] vector) {

        int suma = 0;
        for (int n : vector) {
            suma += n;
        }

        double promedio = (double) suma / vector.length;
        int contador = 0;

        for (int n : vector) {
            if (n > promedio) {
                contador++;
            }
        }

        if (contador == 0) {
            System.out.println("No hay números mayores que el promedio.");
        } else {
            int[] mayores = new int[contador];
            int i = 0;

            for (int n : vector) {
                if (n > promedio) {
                    mayores[i++] = n;
                }
            }

            System.out.println("Promedio: " + promedio);
            System.out.println("Números mayores que el promedio:");
            for (int n : mayores) {
                System.out.print(n + " ");
            }
            System.out.println("\nCantidad: " + contador);
        }
    }
}