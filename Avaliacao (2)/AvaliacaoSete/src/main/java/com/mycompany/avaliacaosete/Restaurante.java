
package com.mycompany.avaliacaosete;

public class Restaurante {
    
    private String nome;
    private String endereco;
    private double nota;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }
    
    public void aumentarNota(){
        double aumentarNota = Entrada.leiaDouble("Digite a nota para aumentar");
        nota = aumentarNota + nota;
        System.out.println("A nota agora é " + nota);
        
    }
    
    public void diminuirNota(){
    double diminuirNota = Entrada.leiaDouble("Digite a nota para diminuir");
    nota = diminuirNota + nota;
    System.out.println("A nota agora é " + nota);
    
    }
    public void imprimeAtributos(){
        System.out.println(nome);
        System.out.println(endereco);
        System.out.println(nota);
    }
        
    
    
}
