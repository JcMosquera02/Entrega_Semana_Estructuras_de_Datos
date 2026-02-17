package c_Ejercicio_Suma_Arreglos_en_Java;

import javax.swing.JOptionPane;

public class ejercicio1 {
    public static void main(String[] args) {
        /* Pedir al usuario cuantos estudiantes hay */
        int n = Integer.parseInt(JOptionPane.showInputDialog("Cuantos estudiantes tienes?"));
        /* Crear arreglos para las notas de dos examenes y la suma */
        int[] examen1 = new int[n];
        int[] examen2 = new int[n];
        int[] totalNotas = new int[n];
        /* Pedir las notas del primer examen */
        for (int i = 0; i < n; i++) {
            examen1[i] = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la nota del primer examen del estudiante " + (i + 1) + ":"));
        }
        /* Pedir las notas del segundo examen */
        for (int i = 0; i < n; i++) {
            examen2[i] = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la nota del segundo examen del estudiante " + (i + 1) + ":"));
        }
        /* Sumar las notas de los dos examenes */
        for (int i = 0; i < n; i++) {
            totalNotas[i] = examen1[i] + examen2[i];
        }
        /* Construir mensaje con los resultados */
        String resultado = "Suma de notas de los examenes:\n";
        for (int i = 0; i < n; i++) {
            resultado += "Estudiante " + (i + 1) + ": " + examen1[i] + " + " + examen2[i] + " = " + totalNotas[i]+ "\n";
        }
        /* Mostrar resultados al usuario */
        JOptionPane.showMessageDialog(null, resultado);
    }
}
