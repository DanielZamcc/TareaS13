/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareas13;
import java.util.Scanner;
public class TareaS13 {
      public static double calcularTotal(double precio, int cantidad) {
        double total = precio * cantidad;
        return total;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double precio;
        int cantidad;
        double resultado;

        System.out.println("Ingrese el precio del producto:");
        precio = sc.nextDouble();

        System.out.println("Ingrese la cantidad de productos:");
        cantidad = sc.nextInt();

        // Llamada al método
        resultado = calcularTotal(precio, cantidad);

        System.out.println("El total de la compra es: " + resultado);
    }
}
  

