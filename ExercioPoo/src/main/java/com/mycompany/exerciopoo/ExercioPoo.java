/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exerciopoo;

/**
 *
 * @author henrique
 */
public class ExercioPoo {

    public static void main(String[] args) {
        
        Bordel b = new Bordel();
        b.setNome("Los Hermanos");
        b.setCor("Rosa");
        b.setEndereco("Av.Capao");
        b.setTelefone("051993245678");
        b.setTamanho(400);
        b.setQuantidadeQuarto(10);
        
        System.out.println(b.getNome());
        System.out.println(b.getCor());
        System.out.println(b.getEndereco());
        System.out.println(b.getQuantidadeQuarto());
        System.out.println(b.getTamanho());
        System.out.println(b.getTelefone());
    }
}