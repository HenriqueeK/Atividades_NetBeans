///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// */
//
//package com.mycompany.atividadevetorcinco;
//
///**
// *
// * @author henrique
// */
//public class AtividadeVetorCinco {
//
//    public static void main(String[] args) {
//        int[] vetor = new int[5];
//        
//        for (int i = 0; i < vetor.length; i++) {
//            
//            vetor[i] = Entrada.leiaInt("Digite um numero");
//                     
//        }
//    
//        for (int i = vetor.length - 1; i >= 0; i--) {
//            
//            System.out.println(vetor[i]);
//        }
//        
//        System.exit(0);
//    }
//}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividadevetorcinco;

import java.util.ArrayList;

/**
 *
 * @author henrique
 */
public class AtividadeVetorCinco {

    public static void main(String[] args) {
        ArrayList<Integer> vetor = new ArrayList();
        
        for (int i = 0; i < 3; i++) {
            
            vetor.add(Entrada.leiaInt("Digite um numero"));
                     
        }
    
        for (int i = vetor.size() - 1; i >= 0; i--) {
            
            System.out.println(vetor.get(i));
        }
        
        System.exit(0);
    }
}
