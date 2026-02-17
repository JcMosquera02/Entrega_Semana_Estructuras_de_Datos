package d_Estructuras_de_datos_ArrayList;

import java.util.ArrayList;

public class Ejercicio1 {
    public static void main(String[] args) {
        /* Crear un ArrayList de tipo String */
        ArrayList<String> nombres = new ArrayList<>();

        /* Agregar 3 nombres */
        nombres.add("Ana");
        nombres.add("Luis");
        nombres.add("Carlos");

        /* Mostrar la lista completa */
        System.out.println("Lista de nombres: " + nombres);

        /* Mostrar cantidad de nombres */
        System.out.println("Cantidad de nombres: " + nombres.size());
    }
}
