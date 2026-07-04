
package com.mycompany.atividadepooquatro;

public class Cachorro {
    
    private String nome;
    private String raca;
    private int idade;
    private double peso;

    /**
     * @return the nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * @param nome the nome to set
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * @return the raca
     */
    public String getRaca() {
        return raca;
    }

    /**
     * @param raca the raca to set
     */
    public void setRaca(String raca) {
        this.raca = raca;
    }

    /**
     * @return the idade
     */
    public int getIdade() {
        return idade;
    }

    /**
     * @param idade the idade to set
     */
    public void setIdade(int idade) {
        this.idade = idade;
    }

    /**
     * @return the peso
     */
    public double getPeso() {
        return peso;
    }

    /**
     * @param peso the peso to set
     */
    public void setPeso(double peso) {
        this.peso = peso;
    }
    
    public void latir(){
        System.out.println("Auauauauauuau");
    }
    
    public void comer(){
        System.out.println("O cachoro esta comendo");
    }
    
    public void imprimeAtributos(){
        System.out.println(nome);
        System.out.println(raca);
        System.out.println(idade);
        System.out.println(peso + "Kg");
    }
    
}
