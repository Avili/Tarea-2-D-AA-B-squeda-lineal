/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package busquedalineal;

/**
 *
 * @author avili
 */
public class BusquedaLineal {

    // Función que realiza la busqueda
    public static int busquedaLineal(int[] arreglo, int valorBuscado) {
        int numeroComparaciones = 0;
        boolean encontrado = false;

        for (int i = 0; i < arreglo.length; i++) {
            numeroComparaciones++;
            if (arreglo[i] == valorBuscado) {
                encontrado = true;
                break; 
            }
        }
        if (encontrado) {
            System.out.println("Valor encontrado");
        } else {
            System.out.println("No se encontro el valor");
        }
        return numeroComparaciones;
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        int[] arreglo = {12, 47, 3, 88, 25, 61, 9, 34, 76, 58, 42, 7, 90, 18, 63, 29, 55, 6, 81, 39};
        int valorBuscado = 30;

        int numeroComparaciones = busquedaLineal(arreglo, valorBuscado);
        System.out.println("Comparaciones realizadas: " + numeroComparaciones);


        
    }
    
}
