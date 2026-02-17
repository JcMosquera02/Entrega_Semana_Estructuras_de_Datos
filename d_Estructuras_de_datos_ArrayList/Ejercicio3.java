package d_Estructuras_de_datos_ArrayList;

import java.util.ArrayList;

import javax.swing.JOptionPane;

public class Ejercicio3 {
    public static void main(String[] args) {
        /* Crear ArrayList */
        ArrayList<String> colores = new ArrayList<>();

        /* Pedir 4 colores */
        for (int i = 0; i < 4; i++) {
            String color = JOptionPane.showInputDialog("Ingrese un color:");
            colores.add(color);
        }

        /* Mostrar lista inicial */
        JOptionPane.showMessageDialog(null, "Lista inicial: " + colores);

        /* Elegir posicion a cambiar */
        int posCambiar = Integer.parseInt(JOptionPane.showInputDialog("¿Que posicion desea cambiar? (0-3)")
        );

        /* Pedir nuevo color */
        String nuevoColor = JOptionPane.showInputDialog("¿Por cual color desea cambiarlo?");
        colores.set(posCambiar, nuevoColor);

        JOptionPane.showMessageDialog(null, "Lista despues del cambio: " + colores);

        /* Preguntar si desea eliminar */
        int opcion = JOptionPane.showConfirmDialog(null, "¿Desea eliminar un color?");

        if (opcion == JOptionPane.YES_OPTION) {

            int posEliminar = Integer.parseInt(JOptionPane.showInputDialog("¿Que posicion desea eliminar?")
            );

            colores.remove(posEliminar);
        }

        /* Mostrar lista final */
        JOptionPane.showMessageDialog(null, "Lista final: " + colores);
    }
}