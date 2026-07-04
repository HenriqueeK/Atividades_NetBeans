
package com.mycompany.programacao.objeto;

public class list4 {
    public static void main(String[] args) {
    
        int n = Entrada.leiaInt("Digite um numero");
        while (n % 2 == 0 || n <= 50){
            n = Entrada.leiaInt("Digite um numero");
        }
        System.exit(0);
    
    }
    
}
