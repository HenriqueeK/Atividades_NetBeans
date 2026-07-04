///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// */
//
//package com.mycompany.atividadevetorquatro;
//
///**
// *
// * @author henrique
// */
//public class AtividadeVetorQuatro {
//
//    public static void main(String[] args) {
//        int[] vetor = new int[6];
//        int maior = 0;
//        
//        for (int i = 0; i < vetor.length; i++) {
//            
//            vetor[i] = Entrada.leiaInt("Digite um numero");
//            if (vetor[i] > maior) {
//                maior = vetor[i];
//                
//            } 
//                     
//        }
//        
//        System.out.println(maior);
//
//        
//        System.exit(0);
//    }
//}


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividadevetorquatro;

import java.util.ArrayList;

/**
 *
 * @author henrique
 */
public class AtividadeVetorQuatro {

    public static void main(String[] args) {
        ArrayList<Integer> vetor = new ArrayList();
        int maior = 0;
        
        for (int i = 0; i < 6; i++) {
            
            vetor.add(Entrada.leiaInt("Digite um numero"));
            if (vetor.get(i) > maior) {
                maior = vetor.get(i);
                
            } 
                     
        }
        
        System.out.println(maior);

        
        System.exit(0);
    }
}