package com.mycompany.atividadepoo;

public class AtividadePoo {
    public static void main(String[] args) {

        Pessoa p = new Pessoa();

        p.setNome("Henrique");
        p.setIdade(20);
        p.setEscolaridade("Ensino medio completo");

        p.imprimiAtributos();
        
    }
}
