package Main;

import java.util.Arrays;
import java.util.Scanner;

public class ordenar3numeros {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[3]; 

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingresa el número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        Arrays.sort(numeros);

        int mayor = numeros[numeros.length - 1];

        System.out.println("El número mayor es: " + mayor);

        sc.close();
    }
}