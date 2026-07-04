/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import model.Bug;

/**
 *
 * @author henrique
 */
public class ControlaBug {
    
    private ArrayList<Bug> bugs = new ArrayList();
    private int id = 1;
    
    public void salvar(Bug b) {
        b.setId(id);
        
        bugs.add(b);
        
        id++;
    }
    
    public void imprimeTodos(){
        for (int i = 0; i < bugs.size(); i++) {
            Bug temp = bugs.get(i);
            temp.imprimeAtributos();
        }
    }
    
    public ArrayList<Bug> recuperarTodos(){
        return bugs;
    }
    
    public void editar(Bug b) {
        for (int i = 0; i < bugs.size(); i++) {
            if (bugs.get(i).getId() == b.getId()) {
                bugs.set(i, b);
                break;
            }
        }
    }
    
    public void excluir(int codigo) {
        for (int i = 0; i < bugs.size(); i++) {
            if (bugs.get(i).getId() == codigo) {
                bugs.remove(i);
                break;
            }
        }
    }
    
    public Bug recuperarUm(int id) {
        for (int i = 0; i < bugs.size(); i++) {
            if (bugs.get(i).getId() == id) {
                return bugs.get(i);
        }
    }
    return null;
    }
    
}
