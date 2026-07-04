
package com.mycompany.programacao.objeto;


public class metodo1 {
 
    public static void main(String[] args) {
        
        int opcao = Entrada.leiaInt("Digite 1 para quadrado, 2 para retangulo e 3 para triangulo");
        
        if(opcao == 1){
            int n1 = Entrada.leiaInt("Digite o lado");
            areaquadrado(n1);
        } else if (opcao == 2){
            int n1 = Entrada.leiaInt("Digite a base");
            int n2 = Entrada.leiaInt("Digite a altura");
            retangulo(n1,n2);
        }
        else{
            int n1 = Entrada.leiaInt("Digite a base");
            int n2 = Entrada.leiaInt("Digite a altura");
            triangulo(n1,n2);
        }
        
        System.exit(0);
    }
    
    
    public static void areaquadrado(int n1){
        int resultado = n1 * n1;
        System.out.println(resultado);
    }
    
    public static void retangulo( int n1, int n2){
        int resultado = n1 * n2;
        System.out.println(resultado);
    
    }
    
    public static void triangulo( int n1, int n2){
        int resultado = (n1 * n2) / 2;
        System.out.println(resultado);
    }
    
}
    
    
