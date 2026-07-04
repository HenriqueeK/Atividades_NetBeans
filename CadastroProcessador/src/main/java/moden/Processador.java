/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package moden;

/**
 *
 * @author henrique
 */
public class Processador {
    
    int codigo;
    String nome;
    String fabricante;
    int nucleo;
    int thread;

    public Processador(String nome, String fabricante, int nucleo, int thread) {
        this.nome = nome;
        this.fabricante = fabricante;
        this.nucleo = nucleo;
        this.thread = thread;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public int getNucleo() {
        return nucleo;
    }

    public void setNucleo(int nucleo) {
        this.nucleo = nucleo;
    }

    public int getThread() {
        return thread;
    }

    public void setThread(int thread) {
        this.thread = thread;
    }
    
    public void imprimeAtributos() {
    
        System.out.println("Código: " + codigo);
        System.out.println("Nome: " + nome);
        System.out.println("Fabricante: " + fabricante);
        System.out.println("Nucleos: " + nucleo);
        System.out.println("Threads: " + thread);
}
    
}
