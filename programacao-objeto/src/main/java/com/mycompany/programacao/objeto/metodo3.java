
package com.mycompany.programacao.objeto;


public class metodo3 {
    public static void main(String[] args) {
        
        
        int opcao = Entrada.leiaInt("Digite 1 se voce torce para o gremio e 2 se torce para os morangos");
        if(opcao == 1){
            System.out.println(gremio());
        } else if (opcao == 2){
            System.out.println(inter());
        }
        else{
            
        }
    
    
        System.exit(0);
    }
    
    
    public static String gremio(){
        
        String gremio = "Gremio e o maior do sul";
        return gremio;
        
    }
    
    public static String inter(){
        
        String inter = "Vacilao";
        return inter;
        
    }
    
}
