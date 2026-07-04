/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programacao.objeto;

public class ProgramacaoObjeto {
    public static void main(String[] args) {
           int quantidade = 0;
        for (int i = 0; i < 10; i++) {
            String nome = Entrada.leiaString("Digite um nome: ");
            if (nome.equals ("Juca")) {
                quantidade ++;
            }
        }
        System.out.println(quantidade);
                
        System.exit(0);

        }
}
