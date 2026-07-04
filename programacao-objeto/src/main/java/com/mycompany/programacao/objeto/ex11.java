
package com.mycompany.programacao.objeto;


public class ex11 {
    public static void main(String[] args) {
        int vetor[] = new int [10];
        int i;
        for (i = 0; i < 10; i++) {
            vetor[i] = Entrada.leiaInt("Digite um numero: ");
        }
        
        for (i = 9; i >= 0; i--) {
            System.out.println(vetor[i]);
        }
        
        System.exit(0);
        
    }
    
}
