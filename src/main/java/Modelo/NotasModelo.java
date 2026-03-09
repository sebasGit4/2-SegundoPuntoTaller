/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author sebas
 */
public class NotasModelo {

    private double n1;
    private double n2;
    private double n3;
    private double n4;
    private double n5;

    public NotasModelo() {
    }

    public NotasModelo(double n1, double n2, double n3, double n4, double n5) {
        this.n1 = n1;
        this.n2 = n2;
        this.n3 = n3;
        this.n4 = n4;
        this.n5 = n5;
    }

    public double getN1() {
        return n1;
    }

    public void setN1(double n1) {
        this.n1 = n1;
    }

    public double getN2() {
        return n2;
    }

    public void setN2(double n2) {
        this.n2 = n2;
    }

    public double getN3() {
        return n3;
    }

    public void setN3(double n3) {
        this.n3 = n3;
    }

    public double getN4() {
        return n4;
    }

    public void setN4(double n4) {
        this.n4 = n4;
    }

    public double getN5() {
        return n5;
    }

    public void setN5(double n5) {
        this.n5 = n5;
    }

    // Metodo para calcular mayores a 3
    public int contarNotasMayores() {
        int contador = 0;

        if (this.n1 > 3.0) {
            contador++;
        }
        if (this.n2 > 3.0) {
            contador++;
        }
        if (this.n3 > 3.0) {
            contador++;
        }
        if (this.n4 > 3.0) {
            contador++;
        }
        if (this.n5 > 3.0) {
            contador++;
        }

        return contador;
    }
    
    // Metodo para calcular iguales a 3
    public int contarNotasIguales() {
        int contador = 0;

        if (this.n1 == 3.0) {
            contador++;
        }
        if (this.n2 == 3.0) {
            contador++;
        }
        if (this.n3 == 3.0) {
            contador++;
        }
        if (this.n4 == 3.0) {
            contador++;
        }
        if (this.n5 == 3.0) {
            contador++;
        }

        return contador;
    }
}

