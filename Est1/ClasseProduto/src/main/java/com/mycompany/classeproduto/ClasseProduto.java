/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.classeproduto;

/**
 *
 * @author henrique
 */
public class ClasseProduto {

    public static void main(String[] args) {
        Produto p = new Produto();
        
        p.setNome(Entrada.leiaString("Digite o produto:"));
        p.setPreco(Entrada.leiaDouble("Digite o preço"));
        p.setQuantidade(Entrada.leiaInt("Digite a quantidade"));
        
        
        p.imprimirAtributo();
        
        p.Comprar();
        p.Comprar();
        p.Comprar();
        
        System.out.println("========================");
        
        p.imprimirAtributo();
        
        System.exit(0);
    }
}
