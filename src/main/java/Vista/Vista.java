/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author sebas
 */
import java.util.Scanner;

public class Vista {
    private Scanner scanner;

    public Vista() {
        scanner = new Scanner(System.in);
    }
    
    
    //pedir notas
    public double pedirNotas(int orden){
        System.out.println("Ingrese la nota (0 - 5): " + orden );
        return scanner.nextDouble();
    }
    
    //mostrar resultado
    public void mostrarResultado(int notasiguales, int notasmayores){
        System.out.println("======================================================" );
        System.out.println("El numero de notas iguales a 3.0 son: " + notasiguales );
        System.out.println("======================================================" );
        System.out.println("El numero de notas mayores a 3.0 son: " + notasmayores );
        System.out.println("======================================================" );
    }
}
