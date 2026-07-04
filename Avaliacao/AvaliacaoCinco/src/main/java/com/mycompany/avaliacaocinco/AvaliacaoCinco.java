/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.avaliacaocinco;

/**
 *
 * @author henrique
 */
public class AvaliacaoCinco {

    public static void main(String[] args) {
        
        Funcionario f = new Funcionario();
        
        f.setNome(Entrada.leiaString("Digite o nome"));
        f.setCargo(Entrada.leiaString("Digite o cargo"));
        f.setSalario(Entrada.leiaDouble("Digite o salario"));
        
        f.imprimeAtributo();
        
        System.out.println("==============================");
        f.aumentarSalario();
        
        f.imprimeAtributo();
        
        System.exit(0);
        
    }
}
