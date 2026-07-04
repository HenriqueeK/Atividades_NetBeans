/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.classealuno;

/**
 *
 * @author henrique
 */
public class ClasseAluno {

    public static void main(String[] args) {
        Aluno a = new Aluno();
        
        a.setNome(Entrada.leiaString("Digite o nome"));
        a.setMatricula(Entrada.leiaInt("Digite a matricula"));
        a.setMedia(Entrada.leiaDouble("Digite a média"));
        
        a.imprimeAtributos();
        
        System.out.println("==============================");
        a.situacao();
        
        System.exit(0);
    }
}
