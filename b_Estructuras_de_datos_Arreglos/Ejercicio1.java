package b_Estructuras_de_datos_Arreglos;

public class Ejercicio1 {
    public static void main(String[] args) {

        /* Declarar arreglo de 5 posiciones */
        int numeros[] = new int[5];

        /* Asignar valores */
        numeros[0] = 10;
        numeros[1] = 20;
        numeros[2] = 30;
        numeros[3] = 40;
        numeros[4] = 50;

        /* Mostrar valores */
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Numero: " + numeros[i]);
        }
    }
}
