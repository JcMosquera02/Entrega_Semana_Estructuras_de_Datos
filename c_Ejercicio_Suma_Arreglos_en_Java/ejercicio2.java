package c_Ejercicio_Suma_Arreglos_en_Java;

import javax.swing.JOptionPane;

public class ejercicio2 {
    public static void main(String[] args) {
        int n = Integer.parseInt(JOptionPane.showInputDialog("Cuantos dias quieres registrar las ventas?"));
        /* Crear arreglos para las ventas de las dos sucursales y el total diario */
        int[] sucursal1 = new int[n];
        int[] sucursal2 = new int[n];
        int[] totalVentas = new int[n];
        /* Pedir las ventas de la primera sucursal */
        for (int i = 0; i < n; i++) {
            sucursal1[i] = Integer.parseInt(JOptionPane.showInputDialog("Ingrese las ventas de la Sucursal 1 para el dia " + (i + 1) + ":"));
        }
        /* Pedir las ventas de la segunda sucursal */
        for (int i = 0; i < n; i++) {
            sucursal2[i] = Integer.parseInt(JOptionPane.showInputDialog("Ingrese las ventas de la Sucursal 2 para el dia " + (i + 1) + ":"));
        }
        /* Sumar las ventas de ambas sucursales para obtener el total diario */
        for (int i = 0; i < n; i++) {
            totalVentas[i] = sucursal1[i] + sucursal2[i];
        }
        /* Construir mensaje con las ventas totales por dia */
        String resultado = "Ventas totales por dia:\n";
        for (int i = 0; i < n; i++) {
            resultado += "Dia " + (i + 1) + ": " + sucursal1[i] + " + " + sucursal2[i] + " = " + totalVentas[i] + "\n";
        }

        /* Mostrar los resultados al usuario */
        JOptionPane.showMessageDialog(null, resultado);
    }
}
