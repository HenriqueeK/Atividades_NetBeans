/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import model.Funcionario;

/**
 *
 * @author henrique
 */
public class ControlaFuncionario {
    
    private ArrayList<Funcionario> funcionarios = new ArrayList();
    private int codigo = 1;
    
    public void salvar(Funcionario f) {
        f.setId(codigo);
        
        funcionarios.add(f);
        
        codigo++;
    }
    
    public void imprimeTodos(){
        for (int i = 0; i < funcionarios.size(); i++) {
            Funcionario temp = funcionarios.get(i);
            temp.imprimeAtributos();
        }
    }
    
    public ArrayList<Funcionario> recuperarTodos(){
        return funcionarios;
    }
    
    public void editar(Funcionario f) {
        for (int i = 0; i < funcionarios.size(); i++) {
            if (funcionarios.get(i).getId() == f.getId()) {
                funcionarios.set(i, f);
                break;
            }
        }
    }
    
    public void excluir(int codigo) {
        for (int i = 0; i < funcionarios.size(); i++) {
            if (funcionarios.get(i).getId() == codigo) {
                funcionarios.remove(i);
                break;
            }
        }
    }
    
    public Funcionario recuperarUm(int codigo) {
        for (int i = 0; i < funcionarios.size(); i++) {
            if (funcionarios.get(i).getId() == codigo) {
                return funcionarios.get(i);
        }
    }
    return null;
    }
    
}
