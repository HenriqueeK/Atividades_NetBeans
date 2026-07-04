
package com.mycompany.programacao.objeto;

public class list6 {
    public static void main(String[] args) {
        
        int contador = 0;
        
        for (int i = 0; i < 10; i++) {
            
            int numero = Entrada.leiaInt("Digite um numero: ");
            if(numero < 0){
                contador++;
            } else {
                
            }

        }
        
        System.out.println("O total de numeros negativo é " + contador);
    
        System.exit(0);
        
    }
    
}
