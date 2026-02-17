package f_Estructuras_de_datos_HashMap;

import java.util.HashMap;
import java.util.Map;

import javax.swing.JOptionPane;

public class Ejercicio3 {
    public static void main(String[] args) {
        Map<String, Integer> personas = new HashMap<>();

        for (int i = 0; i < 3; i++) {
            String nombre = JOptionPane.showInputDialog("Nombre:");
            int edad = Integer.parseInt(
                    JOptionPane.showInputDialog("Edad:"));
            personas.put(nombre, edad);
        }

        String buscar = JOptionPane.showInputDialog("Ingrese nombre a buscar:");

        if (personas.containsKey(buscar)) {
            JOptionPane.showMessageDialog(null,
                    "Edad: " + personas.get(buscar));
        } else {
            JOptionPane.showMessageDialog(null,
                    "Usuario no encontrado");
        }

    }
}
