package d_Estructuras_de_datos_ArrayList;

import java.util.ArrayList;

public class Ejercicio2 {
    public static void main(String[] args) {
        /* Crear un ArrayList de numeros */
        ArrayList<Integer> numeros = new ArrayList<>();

        /* Agregar numeros */
        numeros.add(10);
        numeros.add(20);
        numeros.add(30);

        /* Modificar el numero en la posicion 1 */
        numeros.set(1, 50);

        /* Mostrar la lista */
        System.out.println("Lista modificada: " + numeros);
    }
}