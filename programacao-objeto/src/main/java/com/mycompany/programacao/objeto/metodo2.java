
package com.mycompany.programacao.objeto;

    public class metodo2 {
        public static void main(String[] args) {

        int n = Entrada.leiaInt("Digite um numero");
            System.out.println(cubo(n));
            
            System.exit(0);


        }
        
        public static int cubo(int n){
           int resultado = n*n*n;
           return resultado;
        }
            
 
}

  
