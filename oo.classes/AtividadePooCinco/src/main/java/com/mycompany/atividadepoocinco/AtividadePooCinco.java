/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividadepoocinco;

/**
 *
 * @author henrique
 */
public class AtividadePooCinco {

    public static void main(String[] args) {
        Televisao t = new Televisao();
        
        t.setMarca(Entrada.leiaString("Digite a marca da televisão:"));
        t.setTambanho(Entrada.leiaDouble("Digite o tamanho da televisão (polegadas):"));
        t.setCanalAtual(Entrada.leiaInt("Digite o canal atual:"));
        t.setVolume(Entrada.leiaInt("Digite o volume inicial:"));
       
        t.aumentarVolume();
        t.aumentarVolume();
        t.diminuirVolume();
        t.aumentarVolume();
        t.aumentarVolume();
        
        char n = Entrada.leiaChar("Quer trocar de canal? Digite S para sim");
        if (n == 'S') {
            t.mudarCanal();
         }
        else{
            
        }

        t.imprimeAtributos();
       
        
    }
}
