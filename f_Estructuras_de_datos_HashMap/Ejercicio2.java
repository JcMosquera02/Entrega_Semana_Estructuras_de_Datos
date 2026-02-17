package f_Estructuras_de_datos_HashMap;

import java.util.HashMap;
import java.util.Map;

import javax.swing.JOptionPane;

public class Ejercicio2 {
    public static void main(String[] args) {
        Map<String, Double> productos = new HashMap<>();

        for (int i = 0; i < 4; i++) {
            String producto = JOptionPane.showInputDialog("Ingrese producto:");
            double precio = Double.parseDouble(
                    JOptionPane.showInputDialog("Ingrese precio:"));

            productos.put(producto, precio);
        }

        String lista = "";

        for (String p : productos.keySet()) {
            lista += p + " - $" + productos.get(p) + "\n";
        }

        JOptionPane.showMessageDialog(null, lista);
    }
}
