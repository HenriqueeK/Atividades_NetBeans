/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.programacao.objeto;

public class ex10 {
    public static void main(String[] args) {
       
        int numero = Entrada.leiaInt("Digite um numero: ");
        int quantidade = 0;
        for (int i = 1; i <= numero; i++) {
            if (i % 2 == 0) {
                quantidade ++;
            }
            
        }
        System.out.println(quantidade);
       
        }
    
}
