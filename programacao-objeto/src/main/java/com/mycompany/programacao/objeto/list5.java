
package com.mycompany.programacao.objeto;

public class list5 {
    public static void main(String[] args) {
        
        int soma = 0;
        while (soma <= 200){
            int numero = Entrada.leiaInt("Digite um numero");
            soma = soma + numero;
        }
        
        System.exit(0);
    
    } 
    
}
