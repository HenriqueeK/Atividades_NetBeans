
package com.mycompany.avaliacaocinco;

public class Funcionario {
    
    private String nome;
    private String cargo;
    private double salario;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
    
    public void aumentarSalario(){
        double aumenta = Entrada.leiaDouble("Digite o valor de aumento");
        salario = aumenta + salario;
    }
    
    public void imprimeAtributo(){
        System.out.println(nome);
        System.out.println(cargo);
        System.out.println(salario);
    }
    
}
