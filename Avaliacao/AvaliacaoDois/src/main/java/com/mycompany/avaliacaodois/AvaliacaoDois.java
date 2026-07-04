/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.avaliacaodois;

/**
 *
 * @author henrique
 */
public class AvaliacaoDois {

    public static void main(String[] args) {
        double n1 = Entrada.leiaDouble("Digite um numero");
        double n2 = Entrada.leiaDouble("Digite o segundo numero");
        double n3 = Entrada.leiaDouble("Digite o terceiro numero");
        
        double media = (n1+n2+n3) / 3;
        
        System.out.println("A média é " + media);
        
        System.exit(0);
        
    }
}
