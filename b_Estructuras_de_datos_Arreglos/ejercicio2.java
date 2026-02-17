package b_Estructuras_de_datos_Arreglos;

public class ejercicio2 {
    public static void main(String[] args) {
        /* Declarar arreglo */
        int numeros[] = { 3, 7, 9, 15, 20 };

        /* Numero a buscar */
        int buscar = 9;
        boolean encontrado = false;

        /* Recorrer arreglo */
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscar) {
                encontrado = true;
            }
        }

        /* Mostrar resultado */
        if (encontrado) {
            System.out.println("El numero si esta en el arreglo");
        } else {
            System.out.println("El numero no esta en el arreglo");
        }
    }
}
