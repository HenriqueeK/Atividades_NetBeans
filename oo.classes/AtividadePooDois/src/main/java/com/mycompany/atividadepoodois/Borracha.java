/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividadepoodois;


public class Borracha {
    private String cor;
    private double tamanho;
    private String estadoDeUso;

    /**
     * @return the cor
     */
    public String getCor() {
        return cor;
    }

    /**
     * @param cor the cor to set
     */
    public void setCor(String cor) {
        this.cor = cor;
    }

    /**
     * @return the tamanho
     */
    public double getTamanho() {
        return tamanho;
    }

    /**
     * @param tamanho the tamanho to set
     */
    public void setTamanho(double tamanho) {
        this.tamanho = tamanho;
    }

    /**
     * @return the estadoDeUso
     */
    public String getEstadoDeUso() {
        return estadoDeUso;
    }

    /**
     * @param estadoDeUso the estadoDeUso to set
     */
    public void setEstadoDeUso(String estadoDeUso) {
        this.estadoDeUso = estadoDeUso;
    }
    
    public void apagar(){
        System.out.println("Borracha esta apagando");
    }
    
    public void imprimirAtibutos(){
        System.out.println(cor);
        System.out.println(tamanho + "m");
        System.out.println(estadoDeUso);
    }
}
