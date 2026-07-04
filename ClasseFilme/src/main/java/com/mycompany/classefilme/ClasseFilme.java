
package com.mycompany.classefilme;

public class ClasseFilme {
    
    
    public static void main(String[] args) {
        
        Filme f = CriaFilme.criar("acao");
        f.setTitulo(Entrada.leiaString("Digite o nome do filme:"));
        f.setDiretor(Entrada.leiaString("Digite o nome do diretor"));
        f.setDuracao(Entrada.leiaInt("Digite a duração"));
        f.imprimeAtributos();
        f.reproduzir();

        System.out.println("===================================");

        Filme f2 = CriaFilme.criar("comedia");
        f2.setTitulo(Entrada.leiaString("Digite o nome do filme:"));
        f2.setDiretor(Entrada.leiaString("Digite o nome do diretor"));
        f2.setDuracao(Entrada.leiaInt("Digite a duração"));
        f2.imprimeAtributos();
        f2.reproduzir();

        System.exit(0);
    }
}
