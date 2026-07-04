/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author henrique
 */
public class Aviao {
    
    String marca;
    String modelo;
    int capacidade;
    String cor;
    int anoFabricacao;
    double velocidadeMaxima;
    int id;

    public Aviao(String marca, String modelo, int capacidade, int anoFabricacao) {
        this.marca = marca;
        this.modelo = modelo;
        this.capacidade = capacidade;
        this.anoFabricacao = anoFabricacao;
    }

    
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

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }
    
    public int getAnoFabricacao() {
        return anoFabricacao;
    }

    public void setAnoFabricacao(int anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    public double getVelocidadeMaxima() {
        return velocidadeMaxima;
    }

    public void setVelocidadeMaxima(double velocidadeMaxima) {
        this.velocidadeMaxima = velocidadeMaxima;
    }
    public void imprimeAtributos(){
        System.out.println(id); 
        System.out.println(marca);
        System.out.println(modelo);
        System.out.println(capacidade);
        System.out.println(anoFabricacao);
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
}
