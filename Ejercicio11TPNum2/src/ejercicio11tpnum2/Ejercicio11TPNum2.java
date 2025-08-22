/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio11tpnum2;

import java.util.Scanner;

/**
 *
 * @author admin
 */
public class Ejercicio11TPNum2 {

    /**
     * @param args the command line arguments
     */
    public class DescuentoEspecial {

    // Variable global para el porcentaje de descuento
    static double DESCUENTO_ESPECIAL = 0.10;

    // Método que calcula el descuento especial
    public static void calcularDescuentoEspecial(double precio) {
        double descuentoAplicado = precio * DESCUENTO_ESPECIAL;
        double precioFinal = precio - descuentoAplicado;

        System.out.println("El descuento especial aplicado es: " + descuentoAplicado);
        System.out.println("El precio final con descuento es: " + precioFinal);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Solicitar el precio del producto
        System.out.print("Ingrese el precio del producto: ");
        double precio = scanner.nextDouble();

        // Llamar al método para calcular y mostrar el descuento
        calcularDescuentoEspecial(precio);

        scanner.close();
    }
        
    }
    
}
