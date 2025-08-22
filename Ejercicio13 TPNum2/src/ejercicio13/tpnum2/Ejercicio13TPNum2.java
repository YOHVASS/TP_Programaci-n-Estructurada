/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio13.tpnum2;

/**
 *
 * @author admin
 */
public class Ejercicio13TPNum2 {

    /**
     * @param args the command line arguments
     */
    public class RecursivaArrayPrecios {

    // Función recursiva para imprimir precios
    public static void imprimirPrecios(double[] precios, int indice) {
        if (indice < precios.length) {
            System.out.println("Precio: $" + precios[indice]);
            imprimirPrecios(precios, indice + 1);
        }
    }

    public static void main(String[] args) {
        // a. Declarar e inicializar el array
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};

        // b. Mostrar precios originales
        System.out.println("Precios originales:");
        imprimirPrecios(precios, 0);

        // c. Modificar el precio del tercer producto (índice 2)
        precios[2] = 129.99;
        // d. Mostrar precios modificados
        System.out.println("\nPrecios modificados:");
        imprimirPrecios(precios, 0);
    }
        
    }
    
}
