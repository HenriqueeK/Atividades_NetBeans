
package com.mycompany.atividadecarro;

public class Carro {
    
    private String modelo;
    private String marca;
    private int anoFabricacao;
    private String cor;
    private boolean ligado = false;
    private int velocidade;
    private int marcha = 0;

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getAnoFabricacao() {
        return anoFabricacao;
    }

    public void setAnoFabricacao(int anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void ligar() {
        if (!ligado) {
            ligado = true;
            System.out.println("Carro ligando");
        } else {
            System.out.println("Carro já esta ligad");
        }
    }

    public void desligar() {
        if (ligado) {
            ligado = false;
            System.out.println("Carro Desligando");
        } else {
            System.out.println("Carro já esta desligadoá");
        }
    }
    
    public int getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(int velocidade) {
        this.velocidade = velocidade;
    }
    
    public void acelerar(){
        if(ligado == true){
            
            System.out.println("Acelerando");
            velocidade = velocidade + 15;
            
        }else{
            System.out.println("Carro desligado");
        }
        
    }
    
    public void frear(){
        if(ligado == true){
            System.out.println("Freiando!!");
            velocidade = 0;
        }else{
            System.out.println("Carro desligado");
        }
    }
    
    public void trocarMarcha(){
        if (ligado == true) {
        marcha++;
        System.out.println("Marcha trocada para: " + marcha);
        } else {
        System.out.println("Carro desligado!");
        }
    }
}