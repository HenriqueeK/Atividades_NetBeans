
package com.mycompany.programacao.objeto;

public class list2 {
    public static void main(String[] args) {
        
        int contador = 0;
        for (int i = 0; i < 5; i++) {
            int idade = Entrada.leiaInt("Digite a idade: ");
            if (idade <= 18) {
                contador++;
                
            }
        }
        
        System.out.println(contador);
    
    System.exit(0);
    
    }

}
