/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classefilme;

/**
 *
 * @author henrique
 */
public class CriaFilme {
    
    public static Filme criar(String genero) {
        if (genero.equals("acao")) {
            return new FilmeAcao();
        } else if (genero.equals("comedia")) {
            return new FilmeComedia();
        }
        return null;
    }
}