
package com.mycompany.classealuno;

public class Aluno {
    
    private String nome;
    private int matricula;
    private double media;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public double getMedia() {
        return media;
    }

    public void setMedia(double media) {
        this.media = media;
    }
    
    public void situacao(){
        if(media >= 6){
            System.out.println("Aprovado");
        }else{
            System.out.println("Reprovado");
        }
    }
    
    public void imprimeAtributos(){
        System.out.println(nome);
        System.out.println(matricula);
        System.out.println(media);

    }
    
}
