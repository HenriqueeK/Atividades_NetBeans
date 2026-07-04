
package com.mycompany.atividapootres;


public class Quadrado {
    
    private double lado;


    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }
    
    public void area(){
        lado = lado * lado;
        System.out.println(lado);
    }
}
