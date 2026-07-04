
package com.mycompany.avaliacaooito;

public class Smartphone {
    private String marca;
    private String modelo;
    private double polegadas;
    private String processador;
    private boolean ligado = false;

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getPolegadas() {
        return polegadas;
    }

    public void setPolegadas(double polegadas) {
        this.polegadas = polegadas;
    }

    public String getProcessador() {
        return processador;
    }

    public void setProcessador(String processador) {
        this.processador = processador;
    }
    
    public void ligar(){
         if (!ligado) {
            ligado = true;
            System.out.println("Ligando o celular");
        } else {
            System.out.println("Celular já esta ligado");
        }
    }
    
    public void desligar(){
        
        if (ligado) {
            ligado = false;
            System.out.println("Desligando o celular");
        } else {
            System.out.println("Celular já esta desligado");
        }
        
    }
    
    public void imprimeAtributos(){
        System.out.println(marca);
        System.out.println(modelo);
        System.out.println(polegadas);
        System.out.println(processador);
    }
    
    
    
}
