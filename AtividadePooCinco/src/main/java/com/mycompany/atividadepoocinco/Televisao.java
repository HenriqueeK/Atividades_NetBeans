/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividadepoocinco;


public class Televisao {
    
    private String marca;
    private double tambanho;
    private int canalAtual;
    private int volume;

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getTambanho() {
        return tambanho;
    }

    public void setTambanho(double tambanho) {
        this.tambanho = tambanho;
    }

    public int getCanalAtual() {
        return canalAtual;
    }

    public void setCanalAtual(int canalAtual) {
        this.canalAtual = canalAtual;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }
    
    public void aumentarVolume(){
        volume++;
    }
    
    public void diminuirVolume(){
        volume--;
    }
    
    public void imprimeAtributos(){
        System.out.println("Marca: " + marca);
        System.out.println("Tamanho: " + tambanho + " Polegadas");
        System.out.println("Canal: " + canalAtual);
        System.out.println("Volume: " + volume);
    }
    
    public void mudarCanal(){
        canalAtual = Entrada.leiaInt("Digite o canal:");
        
    }
    
}
