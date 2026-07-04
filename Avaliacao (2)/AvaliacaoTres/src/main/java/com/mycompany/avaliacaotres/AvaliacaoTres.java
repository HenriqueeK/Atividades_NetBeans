/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.avaliacaotres;

/**
 *
 * @author henrique
 */
public class AvaliacaoTres {

    public static void main(String[] args) {
        Estudante e = new Estudante();
        
        e.setNome(Entrada.leiaString("Digite o nome"));
        e.setIdade(Entrada.leiaInt("Digite a idade"));
        e.setEmail(Entrada.leiaString("Digite o email"));
        
        e.imprimeAtributo();
        
        System.out.println("===============================");
        
        Estudante e2 = new Estudante();
        e2.setNome(Entrada.leiaString("Digite o nome"));
        e2.setIdade(Entrada.leiaInt("Digite a idade"));
        e2.setEmail(Entrada.leiaString("Digite o email"));
        
        e2.imprimeAtributo();
        
        System.exit(0);
        
    }
}
