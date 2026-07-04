

package com.mycompany.atividadecarro;


public class AtividadeCarro {

    public static void main(String[] args) {
       
        
        Carro c = new Carro();
        
        c.setModelo("Civic");
        c.setMarca("Honda");
        c.setAnoFabricacao(2020);
        c.setCor("Preto");
        
        c.ligar();
        c.acelerar();
        c.trocarMarcha();
        c.frear();
        c.desligar();
    }
        
}
