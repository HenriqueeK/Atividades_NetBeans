
package com.mycompany.programacao.objeto;

public class list7 {
    public static void main(String[] args) {
        
        int contador = 0;
        
        for (int i = 0; i < 15; i++) {
            
            int numero = Entrada.leiaInt("Digite um numero: ");
            if(numero >= 10 || numero <= 50){
                contador++;
            } else {
                
            }

        }
        
        System.out.println(contador);
        
        System.exit(0);
        
    }
    
}
