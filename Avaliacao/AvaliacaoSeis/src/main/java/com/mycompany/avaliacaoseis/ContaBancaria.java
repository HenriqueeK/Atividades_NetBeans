
package com.mycompany.avaliacaoseis;

public class ContaBancaria {
    
    private String titular;
    private double saldo;
    private int numeroConta;

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }
    
    public void sacar(){
        double valorSacar = Entrada.leiaDouble("Digite o valor sacado");
        if(valorSacar>saldo){
            System.out.println("Você não pode sacar mais do que já tem");
        } else{
            saldo = saldo - valorSacar;
            System.out.println("Seu saldo agora é " + saldo);
        }
    }
    
    public void depositar(){
        double valorDeposito = Entrada.leiaDouble("Digite o valor a ser depositado");
        saldo = valorDeposito + saldo;
        
        System.out.println("Seu saldo agora é " + saldo);
    }
    
    public void imprimeAtributo(){
        System.out.println(titular);
        System.out.println(saldo);
        System.out.println(numeroConta);
    }
    
    
    
    
}
