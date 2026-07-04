/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import entidades.Planeta;
import java.util.ArrayList;

/**
 *
 * @author roveda
 */
public class ControlaPlaneta {
    
    ArrayList<Planeta> ps = new ArrayList<Planeta>();
    
    public void salvar(Planeta p){
        ps.add(p);
    }
    
    public void imprimirTodos(){
        for (int i = 0; i < ps.size(); i++) {
            System.out.println(ps.get(i).getNome());
//            System.out.println(ps[i]);
        }
    }
    
    public ArrayList<Planeta> recuperarTodos(){
        return ps;
    }
}
