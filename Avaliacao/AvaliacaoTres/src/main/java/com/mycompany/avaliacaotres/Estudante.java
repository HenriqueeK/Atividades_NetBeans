
package com.mycompany.avaliacaotres;

public class Estudante {
    
    private String nome;
    private int idade;
    private String email;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    public void imprimeAtributo(){
        System.out.println(nome);
        System.out.println(idade);
        System.out.println(email);
    }
    
    
}
