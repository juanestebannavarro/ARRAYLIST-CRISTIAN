package ARRAYLIST;
import java.util.ArrayList;

public class EJERCICIO_1 {
    public static void main(String[] args) {
        ArrayList<String> nombres = new ArrayList<>();

        nombres.add("Juan");
        nombres.add("Ana");
        nombres.add("Pedro");

        for (String nombre : nombres) {
            System.out.println(nombre);
        }
    }
}


// Ejercicio: Lista de nombres