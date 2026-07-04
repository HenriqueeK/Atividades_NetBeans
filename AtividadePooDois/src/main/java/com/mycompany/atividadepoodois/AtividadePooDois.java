

package com.mycompany.atividadepoodois;


public class AtividadePooDois {

    public static void main(String[] args) {
        Borracha b = new Borracha();
        
        b.setCor("Amarelo");
        b.setTamanho(13);
        b.setEstadoDeUso("Quase acabando");
        b.apagar();
        
        b.imprimirAtibutos();
        
        Borracha b2 = new Borracha();
        
        b2.setCor("Rosa");
        b2.setTamanho(3);
        b2.setEstadoDeUso("Nova");
        b2.apagar();
        
        b.imprimirAtibutos();
        
        
        
        
    }
}
