///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// */
//
//package com.mycompany.atividadevetortres;
//
///**
// *
// * @author henrique
// */
//public class AtividadeVetorTres {
//
//    public static void main(String[] args) {
//        String[] vetor = new String[5];
//        
//        for (int i = 0; i < vetor.length; i++) {
//            
//            vetor[i] = Entrada.leiaString("Digite um nome:");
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

package com.mycompany.atividadevetortres;

import java.util.ArrayList;

/**
 *
 * @author henrique
 */
public class AtividadeVetorTres {

    public static void main(String[] args) {
        ArrayList<String> vetor = new ArrayList();
        
        for (int i = 0; i < 15; i++) {
            
            vetor.add(Entrada.leiaString("Digite um nome"));
            System.out.println(vetor);
         
        }
        
        System.exit(0);
    }
}
