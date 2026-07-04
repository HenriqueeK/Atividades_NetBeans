///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// */
//
//package com.mycompany.vetoratividadeum;
//
///**
// *
// * @author henrique
// */
//public class VetorAtividadeUm {
//
//    public static void main(String[] args) {
//        int[] vetor = new int[15];
//        
//        for (int i = 0; i < vetor.length; i++) {
//            
//            vetor[i] = Entrada.leiaInt("Digite um numero");
//            System.out.println(vetor[i]);
//         
//        }
//        
//        System.exit(0);
//    }
//}



/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.vetoratividadeum;

import java.util.ArrayList;

/**
 *
 * @author henrique
 */
public class VetorAtividadeUm {

    public static void main(String[] args) {
        
        ArrayList<Integer> vetor = new ArrayList();
        
        for (int i = 0; i < 15; i++) {
            
            vetor.add(Entrada.leiaInt("Digite um numero"));
            System.out.println(vetor.get(i));
         
        }
        
        
        System.exit(0);
    }
}
