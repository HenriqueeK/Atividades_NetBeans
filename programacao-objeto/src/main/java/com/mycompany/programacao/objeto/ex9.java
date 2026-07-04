/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.programacao.objeto;

public class ex9 {
    public static void main(String[] args) {

        int tem_a = 0;
        int tem_o = 0;
        for (int i = 0; i <= 10; i++) {
        String nome = Entrada.leiaString("Digite um nome: ");
        if (nome.startsWith("A")){
            tem_a ++;
        } else if (nome.endsWith("o")){
            tem_o ++;
        } else {
            
        }
        }
        System.out.println("Nomes que começam com A: " + tem_a);
        System.out.println("Nomes que terminam com o: " + tem_o);
        
        System.exit(0);

    }
    
}
