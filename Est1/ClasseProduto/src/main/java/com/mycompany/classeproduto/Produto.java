
package com.mycompany.classeproduto;

public class Produto {
    
    private String nome;
    private double preco;
    private int quantidade;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
    
   public void Comprar (){
       quantidade--;
   }
   
   public void imprimirAtributo(){
       System.out.println(nome);
       System.out.println(preco);
       System.out.println(quantidade);
   }
}
