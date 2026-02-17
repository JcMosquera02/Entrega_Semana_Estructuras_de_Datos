package e_Estructuras_de_datos_HashTable;

import java.util.Hashtable;
import java.util.Enumeration;
import javax.swing.JOptionPane;

class Estudiante {
    private String nombre;
    private int edad;

    public Estudiante(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }
}

public class Ejercicio3 {
    public static void main(String[] args) {

        /* Crear Hashtable */
        Hashtable<String, Estudiante> tabla = new Hashtable<>();

        int op = JOptionPane.YES_OPTION;

        /* Ciclo para registrar varios estudiantes */
        while (op == JOptionPane.YES_OPTION) {

            /* Pedir datos */
            String doc = JOptionPane.showInputDialog("Documento:");
            String nombre = JOptionPane.showInputDialog("Nombre:");
            int edad = Integer.parseInt(
                    JOptionPane.showInputDialog("Edad:"));

            /* Guardar en la tabla */
            tabla.put(doc, new Estudiante(nombre, edad));

            /* Preguntar si desea continuar */
            op = JOptionPane.showConfirmDialog(null,
                    "¿Registrar otro estudiante?");
        }
        /* Recorrer el Hashtable usando Enumeration */
        Enumeration<String> claves = tabla.keys();
        String resultado = "";

        while (claves.hasMoreElements()) {
            String clave = claves.nextElement();
            Estudiante e = tabla.get(clave);

            resultado += "Doc: " + clave +
                    " Nombre: " + e.getNombre() +
                    " Edad: " + e.getEdad() + "\n";
        }
        /* Mostrar estudiantes registrados */
        JOptionPane.showMessageDialog(null,
                "Estudiantes registrados:\n" + resultado);
    }
}
