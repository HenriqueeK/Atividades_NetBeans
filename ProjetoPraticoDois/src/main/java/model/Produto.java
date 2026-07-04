/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author henrique
 */
public class Produto {
    
    private int id;
    private String nome;
    private String categoria;
    private String marca;
    private double preco;
    private int qtdEstoque;
    private String descricao;

    public Produto(String nome, String categoria, String marca, double preco, int qtdEstoque) {
        this.nome = nome;
        this.categoria = categoria;
        this.marca = marca;
        this.preco = preco;
        this.qtdEstoque = qtdEstoque;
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

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQtdEstoque() {
        return qtdEstoque;
    }

    public void setQtdEstoque(int qtdEstoque) {
        this.qtdEstoque = qtdEstoque;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public void imprimeAtributos() {
    System.out.println("ID: " + id);
    System.out.println("Nome: " + nome);
    System.out.println("Categoria: " + categoria);
    System.out.println("Marca: " + marca);
    System.out.println("Preço: " + preco);
    System.out.println("Qtd Estoque: " + qtdEstoque);
    System.out.println("Descrição: " + descricao);
    }
    
    
}
