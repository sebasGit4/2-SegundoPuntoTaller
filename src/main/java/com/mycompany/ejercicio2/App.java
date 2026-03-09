/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio2;

/**
 *
 * @author sebas
 */
import Vista.Vista;
import Modelo.NotasModelo;

public class App {

    public static void main(String[] args) {
        
        //instanciar 
        Vista vista = new Vista();
        NotasModelo modelo = new NotasModelo();
        
        //pedir datos
        double n1 = vista.pedirNotas(1);
        double n2 = vista.pedirNotas(2);
        double n3 = vista.pedirNotas(3);
        double n4 = vista.pedirNotas(4);
        double n5 = vista.pedirNotas(5);       
        
        // enviar datos al modelo
        
        modelo.setN1(n1);
        modelo.setN2(n2);
        modelo.setN3(n3);
        modelo.setN4(n4);
        modelo.setN5(n5);
        
        // calcular notas iguales o mayores
        
        int iguales = modelo.contarNotasIguales();
        int mayores = modelo.contarNotasMayores();
        
        // resultado
        vista.mostrarResultado(iguales, mayores);
    }
}
