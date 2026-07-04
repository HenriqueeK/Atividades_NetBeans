/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import model.Produto;

/**
 *
 * @author henrique
 */
public class ControlaProduto {
    
    private ArrayList<Produto> produtos = new ArrayList();
    private int codigo = 1;
    
    public void salvar(Produto p) {
        p.setId(codigo);
        
        produtos.add(p);
        
        codigo++;
    }
    
    public void imprimeTodos(){
        for (int i = 0; i < produtos.size(); i++) {
            Produto temp = produtos.get(i);
            temp.imprimeAtributos();
        }
    }
    
    public ArrayList<Produto> recuperarTodos(){
        return produtos;
    }
    
    public void editar(Produto p) {
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getId() == p.getId()) {
                produtos.set(i, p);
                break;
            }
        }
    }
    
    public void excluir(int codigo) {
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getId() == codigo) {
                produtos.remove(i);
                break;
            }
        }
    }
    
    public Produto recuperarUm(int codigo) {
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getId() == codigo) {
                return produtos.get(i);
        }
    }
    return null;
    }
    
}
