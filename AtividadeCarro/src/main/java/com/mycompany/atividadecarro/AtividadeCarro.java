

package com.mycompany.atividadecarro;


public class AtividadeCarro {
    
    public static void main(String[] args) {

        Carro c = new Carro.Builder()
                .modelo("Civic")
                .marca("Honda")
                .anoFabricacao(2020)
                .cor("Preto")
                .build();
        
        c.imprimeAtributos();
        c.ligar();
        c.acelerar();
        c.trocarMarcha();
        c.frear();
        c.desligar();
    }
}