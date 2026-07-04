/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.avaliacaooito;

/**
 *
 * @author henrique
 */
public class AvaliacaoOito {

    public static void main(String[] args) {
        Smartphone s = new Smartphone();
        
        s.setModelo(Entrada.leiaString("Digite o modelo"));
        s.setMarca(Entrada.leiaString("Digite a marca"));
        s.setPolegadas(Entrada.leiaDouble("Digite as polegadas"));
        s.setProcessador(Entrada.leiaString("Digite o processador"));
        
        s.imprimeAtributos();
        
        s.desligar();
        s.ligar();
        
        s.ligar();
        s.desligar();
        
        System.exit(0);
    }
    
}
