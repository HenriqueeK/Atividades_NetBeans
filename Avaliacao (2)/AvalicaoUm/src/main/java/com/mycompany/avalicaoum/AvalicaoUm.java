/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.avalicaoum;

/**
 *
 * @author henrique
 */
public class AvalicaoUm {

    public static void main(String[] args) {
        int n1 = Entrada.leiaInt("Digite um numero");
        int n2 = Entrada.leiaInt("Digite o segundo numero");
        int n3 = Entrada.leiaInt("Digite mais um numero");
        
        double soma = (n1 + n2) / n3;
        
        System.out.println("O resultado é " + soma);
        
        System.exit(0);
        
    }
}
