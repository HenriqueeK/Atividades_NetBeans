/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author henrique
 */
public class Funcionario {
    
    private int id;
    private String nome;
    private String cpf;
    private String cargo;
    private String telefone;
    private String email;
    private double salario;

    public Funcionario(String nome, String cpf, String cargo, String telefone, String email, double salario) {
        this.nome = nome;
        this.cpf = cpf;
        this.cargo = cargo;
        this.telefone = telefone;
        this.email = email;
        this.salario = salario;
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

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
    
    public void imprimeAtributos() {
    System.out.println("ID: " + id);
    System.out.println("Nome: " + nome);
    System.out.println("CPF: " + cpf);
    System.out.println("Cargo: " + cargo);
    System.out.println("Telefone: " + telefone);
    System.out.println("E-mail: " + email);
    System.out.println("Salário: " + salario);
    }
    
}
