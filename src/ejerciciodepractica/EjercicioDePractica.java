package ejerciciodepractica;

import java.util.Scanner;

public class EjercicioDePractica {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // de esta forma se llaman los metodos desde la clase VectorOperaciones para que corra el programa
        int[] vector = VectorOperaciones.llenarVector(sc);
        VectorOperaciones.mostrarVector(vector);
        VectorOperaciones.buscarNumero(vector, sc);
        VectorOperaciones.mostrarMayorYMenor(vector);
        VectorOperaciones.mostrarMultiplos(vector, sc);
        VectorOperaciones.mostrarSuma(vector);
        VectorOperaciones.mostrarMayoresAlPromedio(vector);
    }
}