package e_Estructuras_de_datos_HashTable;
import java.util.Hashtable;
import javax.swing.JOptionPane;

/* Clase Empleado */
class Empleado {
    private double salario;

    public Empleado(double salario) {
        this.salario = salario;
    }

    public double getSalario() { return salario; }
}

public class Ejercicio2 {
    public static void main(String[] args) {

        /* Crear Hashtable */
        Hashtable<String, Empleado> tabla = new Hashtable<>();

        int op = JOptionPane.YES_OPTION;

        /* Registrar varios empleados */
        while(op == JOptionPane.YES_OPTION) {

            /* Pedir datos */
            String nombre = JOptionPane.showInputDialog("Empleado:");
            double salario = Double.parseDouble(
                    JOptionPane.showInputDialog("Salario:")
            );

            /* Guardar empleado */
            tabla.put(nombre, new Empleado(salario));

            /* Preguntar si desea continuar */
            op = JOptionPane.showConfirmDialog(null,
                    "¿Registrar otro empleado?");
        }

        JOptionPane.showMessageDialog(null,
                "Total empleados: " + tabla.size());
    }
}
