package e_Estructuras_de_datos_HashTable;
import java.util.Hashtable;
import javax.swing.JOptionPane;

public class Ejercicio1 {

    public static void main(String[] args) {

        /* Crear Hashtable */
        Hashtable<String, String> tabla = new Hashtable<>();

        int op = JOptionPane.YES_OPTION;

        /* Registrar varios usuarios */
        while(op == JOptionPane.YES_OPTION) {

            /* Pedir usuario */
            String user = JOptionPane.showInputDialog("Usuario:");

            /* Verificar si ya existe */
            if(tabla.containsKey(user)) {
                JOptionPane.showMessageDialog(null,
                        "El usuario ya existe, ingrese otro");
                continue; /* vuelve a pedir datos */
            }

            /* Pedir contraseña */
            String pass = JOptionPane.showInputDialog("Contraseña:");

            /* Guardar usuario */
            tabla.put(user, pass);

            /* Preguntar si desea continuar */
            op = JOptionPane.showConfirmDialog(null,
                    "¿Registrar otro usuario?");
        }

        JOptionPane.showMessageDialog(null,
                "Total usuarios registrados: " + tabla.size());
    }
}
