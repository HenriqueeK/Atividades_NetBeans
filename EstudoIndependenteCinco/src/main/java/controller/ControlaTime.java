/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import model.Time;

/**
 *
 * @author henrique
 */
public class ControlaTime {
    
    private ArrayList<Time> times = new ArrayList();
    private int codigo = 1;

    public void salvar(Time t) {
        t.setCodigo(codigo);
        times.add(t);
        codigo++;
    }

    public void imprimeTodos() {
        for (int i = 0; i < times.size(); i++) {
            Time temp = times.get(i);
            temp.imprimeAtributos();
        }
    }
    
}
