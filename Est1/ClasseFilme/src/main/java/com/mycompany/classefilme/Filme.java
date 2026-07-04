/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classefilme;

/**
 *
 * @author henrique
 */
public class Filme {
    
    private String titulo;
    private String diretor;
    private int duracao;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }
    
    public void reproduzir(){
        System.out.println("Reproduzindo Filme");
    }
    
    public void imprimeAtributos(){
        System.out.println(titulo);
        System.out.println(diretor);
        System.out.println(duracao);
    }
    
}
