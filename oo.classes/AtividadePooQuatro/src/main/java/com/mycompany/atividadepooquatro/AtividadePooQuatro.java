/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividadepooquatro;

/**
 *
 * @author henrique
 */
public class AtividadePooQuatro {

    public static void main(String[] args) {
        Cachorro c = new Cachorro();
        c.setNome("Leitaozinho");
        c.setIdade(10);
        c.setPeso(20);
        c.setRaca("Pitbull");
        
        c.imprimeAtributos();
        c.comer();
        c.latir();
        
        Cachorro c2 = new Cachorro();
        c2.setNome("Panda");
        c2.setIdade(5);
        c2.setPeso(10);
        c2.setRaca("Caramelo");
        
        c2.imprimeAtributos();
        c2.comer();
        c2.latir();
        c2.latir();
        c2.latir();
        //
        
        
    }
}
