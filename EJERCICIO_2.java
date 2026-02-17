package ARRAYLIST;

import java.util.ArrayList;

public class EJERCICIO_2 {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>();
        numeros.add(10);
        numeros.add(20);
        numeros.add(30);

        int suma = 0;
        for (int n : numeros) {
            suma += n;
        }

        System.out.println("Suma: " + suma);
    }
}


// Ejercicio: Suma de números