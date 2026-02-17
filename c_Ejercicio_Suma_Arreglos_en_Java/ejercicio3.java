package c_Ejercicio_Suma_Arreglos_en_Java;

import javax.swing.JOptionPane;

public class ejercicio3 {
    public static void main(String[] args) {
        // Preguntar cuantos empleados hay
        int n = Integer.parseInt(JOptionPane.showInputDialog("Cuantos empleados hay?"));
        // Crear arreglos para las horas de cada semana y total
        int[] semana1 = new int[n];
        int[] semana2 = new int[n];
        int[] totalHoras = new int[n];
        // Pedir horas de la Semana 1
        for (int i = 0; i < n; i++) {
            semana1[i] = Integer.parseInt(JOptionPane
                    .showInputDialog("Ingrese las horas trabajadas en la Semana 1 del empleado " + (i + 1) + ":"));
        }
        // Pedir horas de la Semana 2
        for (int i = 0; i < n; i++) {
            semana2[i] = Integer.parseInt(JOptionPane
                    .showInputDialog("Ingrese las horas trabajadas en la Semana 2 del empleado " + (i + 1) + ":"));
        }
        // Sumar horas de ambas semanas
        for (int i = 0; i < n; i++) {
            totalHoras[i] = semana1[i] + semana2[i];
        }
        // Construir mensaje con los totales
        String mensaje = "Total de horas trabajadas por empleado:\n";
        for (int i = 0; i < n; i++) {
            mensaje += "Empleado " + (i + 1) + ": " + semana1[i] + " + " + semana2[i] + " = " + totalHoras[i] + "\n";
        }
        // Mostrar resultados
        JOptionPane.showMessageDialog(null, mensaje);
    }
}