/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author henrique
 */
public class Bug {
    
    private int id;
    private String nome;
    private String tecnologia;
    private String dificuldade;
    private int coposDeCafe;

    public Bug(String nome, String tecnologia, String dificuldade, int coposDeCafe) {
        this.nome = nome;
        this.tecnologia = tecnologia;
        this.dificuldade = dificuldade;
        this.coposDeCafe = coposDeCafe;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDificuldade() {
        return dificuldade;
    }

    public void setDificuldade(String dificuldade) {
        this.dificuldade = dificuldade;
    }

    public int getCoposDeCafe() {
        return coposDeCafe;
    }

    public void setCoposDeCafe(int coposDeCafe) {
        this.coposDeCafe = coposDeCafe;
    }
    
    public void imprimeAtributos() {
    
        System.out.println("Código: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Tecnologia: " + tecnologia);
        System.out.println("Dificuldade: " + dificuldade);
        System.out.println("Copos de Café: " + coposDeCafe);
    }
    
    public String getTecnologia() {
        return tecnologia;
    }

    public void setTecnologia(String tecnologia) {
        this.tecnologia = tecnologia;
    }
    
    
    
}
