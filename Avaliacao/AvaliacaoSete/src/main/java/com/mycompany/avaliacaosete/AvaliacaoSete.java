/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.avaliacaosete;

/**
 *
 * @author henrique
 */
public class AvaliacaoSete {

    public static void main(String[] args) {
        Restaurante r = new Restaurante();
        
        r.setNome(Entrada.leiaString("Digite o nome"));
        r.setEndereco(Entrada.leiaString("Digite o endereço"));
        r.setNota(Entrada.leiaDouble("Digite a nota"));
        
        r.imprimeAtributos();
        
        int opcao = Entrada.leiaInt("Digite 1 para aumentar e 2 para subtrair a nota");
        if(opcao == 1){
            r.aumentarNota();
        } else if(opcao == 2 ){
            r.diminuirNota();
        }
        
        r.imprimeAtributos();
        
        System.exit(0);
 
    }
}
