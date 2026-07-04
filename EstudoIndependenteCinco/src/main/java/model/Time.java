/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author henrique
 */
public class Time {
    
    private int codigo;
    private String nome;
    private String pais;
    private String titulos;

    public Time(String nome, String pais, String titulos) {
        this.nome = nome;
        this.pais = pais;
        this.titulos = titulos;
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

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getTitulos() {
        return titulos;
    }

    public void setTitulos(String titulos) {
        this.titulos = titulos;
    }
    
    public void imprimeAtributos() {
        System.out.println("Código: " + codigo);
        System.out.println("Nome: " + nome);
        System.out.println("País: " + pais);
        System.out.println("Títulos: " + titulos);
        System.out.println("----------");
    }
    
}
