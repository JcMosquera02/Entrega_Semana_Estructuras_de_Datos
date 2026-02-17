package f_Estructuras_de_datos_HashMap;

import java.util.HashMap;
import java.util.Map;

import javax.swing.JOptionPane;

public class Ejercicio1 {
    public static void main(String[] args) {
        Map<String, Integer> personas = new HashMap<>();

        for (int i = 0; i < 3; i++) {
            String nombre = JOptionPane.showInputDialog("Ingrese nombre:");
            int edad = Integer.parseInt(
                    JOptionPane.showInputDialog("Ingrese edad:")
            );

            personas.put(nombre, edad);
        }

        String resultado = "";

        for (String nombre : personas.keySet()) {
            resultado += nombre + " - " + personas.get(nombre) + " años\n";
        }

        JOptionPane.showMessageDialog(null, resultado);
    
    }
}
