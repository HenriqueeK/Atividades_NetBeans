/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import model.Pet;

/**
 *
 * @author henrique
 */
public class ControlaPet {
    
    private ArrayList<Pet> pets = new ArrayList();
    private int codigo = 1;
    
    public void salvar(Pet p) {
        p.setId(codigo);
        
        pets.add(p);
        
        codigo++;
    }
    
    public void imprimeTodos(){
        for (int i = 0; i < pets.size(); i++) {
            Pet temp = pets.get(i);
            temp.imprimeAtributos();
        }
    }
    
    public ArrayList<Pet> recuperarTodos(){
        return pets;
    }
    
    public void editar(Pet p) {
        for (int i = 0; i < pets.size(); i++) {
            if (pets.get(i).getId() == p.getId()) {
                pets.set(i, p);
                break;
            }
        }
    }
    
    public void excluir(int codigo) {
        for (int i = 0; i < pets.size(); i++) {
            if (pets.get(i).getId() == codigo) {
                pets.remove(i);
                break;
            }
        }
    }
    
    public Pet recuperarUm(int codigo) {
        for (int i = 0; i < pets.size(); i++) {
            if (pets.get(i).getId() == codigo) {
                return pets.get(i);
        }
    }
    return null;
    }
    

    
}
