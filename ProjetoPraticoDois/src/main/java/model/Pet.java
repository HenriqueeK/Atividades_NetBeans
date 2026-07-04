/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author henrique
 */
public class Pet {
    
    private int id;
    private String nome;
    private String especie;
    private String raca;
    private int idade;
    private int porte;
    private String observacao;

    public Pet(String nome, String especie, String raca, int idade, int porte) {
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.idade = idade;
        this.porte = porte;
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

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }
    
    public int getPorte() {
        return porte;
    }

    public void setPorte(int porte) {
        this.porte = porte;
    }
    
    public void imprimeAtributos() {
    System.out.println("ID: " + id);
    System.out.println("Nome: " + nome);
    System.out.println("Especie: " + especie);
    System.out.println("Raça: " + raca);
    System.out.println("Idade: " + idade);
    System.out.println("Porte: " + porte);
    System.out.println("Observação: " + observacao);
    }
    
}
