/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controler;

import java.util.ArrayList;
import model.Jogo;

/**
 *
 * @author henrique
 */
public class ControlaJogo {
        
    private ArrayList<Jogo> jogos = new ArrayList();
    private int codigo = 1;
    
    public void salvar(Jogo j) {
        j.setId(codigo);
        
        jogos.add(j);
        
        codigo++;
    }
//    
//    public void imprimeTodos(){
//        for (int i = 0; i < jogos.size(); i++) {
//            Jogo temp = jogos.get(i);
//            temp.imprimeAtributos();
//        }
//    }
    
    public ArrayList<Jogo> recuperarTodos(){
        return jogos;
    }
    
    public void editar(Jogo p) {
        for (int i = 0; i < jogos.size(); i++) {
            if (jogos.get(i).getId() == p.getId()) {
                jogos.set(i, p);
                break;
            }
        }
    }
    
    public void excluir(int codigo) {
        for (int i = 0; i < jogos.size(); i++) {
            if (jogos.get(i).getId() == codigo) {
                jogos.remove(i);
                break;
            }
        }
    }
    
    public Jogo recuperarUm(int codigo) {
        for (int i = 0; i < jogos.size(); i++) {
            if (jogos.get(i).getId() == codigo) {
                return jogos.get(i);
        }
    }
    return null;
    }
}
