///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// */
//
//package com.mycompany.atividadevetordois;
//
///**
// *
// * @author henrique
// */
//public class AtividadeVetorDois {
//
//    public static void main(String[] args) {
//        
//        int par = 0;
//        int impar = 0;
//        
//        int[] vetor = new int[15];
//        
//        for (int i = 0; i < vetor.length; i++) {
//            
//            vetor[i] = Entrada.leiaInt("Digite um numero");
//            
//            if(vetor[i] % 2 == 0){
//                par++;
//            } else{
//                impar++;
//            }
//         
//        }
//        
//            System.out.println("Par: " + par);
//            System.out.println("Impar: " + impar);
//        
//        System.exit(0);
//    }
//}


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividadevetordois;

import java.util.ArrayList;

/**
 *
 * @author henrique
 */
public class AtividadeVetorDois {

    public static void main(String[] args) {
        
        int par = 0;
        int impar = 0;
        
        ArrayList<Integer> vetor = new ArrayList();
            
        for (int i = 0; i < 15; i++) {
            
            vetor.add(Entrada.leiaInt("Digite um numero"));
            
            if(vetor.get(i) % 2 == 0){
                par++;
            } else{
                impar++;
            }
         
        }
        
            System.out.println("Par: " + par);
            System.out.println("Impar: " + impar);
        
        System.exit(0);
    }
}