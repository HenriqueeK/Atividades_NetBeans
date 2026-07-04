/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.avaliacaoquatro;

/**
 *
 * @author henrique
 */
public class AvaliacaoQuatro {

    public static void main(String[] args) {
        
        Quadrado q = new Quadrado();
        
        q.setLado(Entrada.leiaDouble("Digite o lado"));
        
        q.area();
        
        System.exit(0);
        
    }
}
