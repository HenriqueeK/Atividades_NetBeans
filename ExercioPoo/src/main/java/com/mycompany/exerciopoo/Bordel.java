
package com.mycompany.exerciopoo;


public class Bordel {
    
    private String nome;
    private String cor;
    private String telefone;
    private String endereco;
    private double tamanho;
    private int quantidadeQuarto;
    /**
     * @return the nome
     */
    
    public void abrir (){
        System.out.println("Aberto");
    }
    
    public void fechar (){
        System.out.println("Fechado");
    }
    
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
     * @return the cor
     */
    public String getCor() {
        return cor;
    }

    /**
     * @param cor the cor to set
     */
    public void setCor(String cor) {
        this.cor = cor;
    }

    /**
     * @return the telefone
     */
    public String getTelefone() {
        return telefone;
    }

    /**
     * @param telefone the telefone to set
     */
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    /**
     * @return the endereco
     */
    public String getEndereco() {
        return endereco;
    }

    /**
     * @param endereco the endereco to set
     */
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    /**
     * @return the tamanho
     */
    public double getTamanho() {
        return tamanho;
    }

    /**
     * @param tamanho the tamanho to set
     */
    public void setTamanho(double tamanho) {
        this.tamanho = tamanho;
    }

    /**
     * @return the quantidadeQuarto
     */
    public int getQuantidadeQuarto() {
        return quantidadeQuarto;
    }

    /**
     * @param quantidadeQuarto the quantidadeQuarto to set
     */
    public void setQuantidadeQuarto(int quantidadeQuarto) {
        this.quantidadeQuarto = quantidadeQuarto;
    }
    
}
