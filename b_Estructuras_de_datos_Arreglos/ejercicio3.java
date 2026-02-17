package b_Estructuras_de_datos_Arreglos;

public class ejercicio3 {
    public static void main(String[] args) {
        /* Declarar arreglo */
        int numeros[] = { 5, 8, 12, 20 };

        /* Variable acumuladora */
        int suma = 0;

        /* Recorrer y sumar */
        for (int i = 0; i < numeros.length; i++) {
            suma = suma + numeros[i];
        }

        /* Mostrar resultado */
        System.out.println("La suma total es: " + suma);
    }

}