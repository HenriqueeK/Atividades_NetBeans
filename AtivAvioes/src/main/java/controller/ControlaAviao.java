/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import model.Aviao;

/**
 *
 * @author henrique
 */
public class ControlaAviao {
        private ArrayList<Aviao> avioes = new ArrayList();
        private int id = 1;
        
    public void salvar(Aviao aviao){
        aviao.setId(id);
        avioes.add(aviao);
        id++;
    }
    
    public void excluir(int id) {
        Aviao temp = procura(id);
        avioes.remove(temp);
    }
    
    public void excluir(Aviao a){
        avioes.remove(a);
    }
    
    public void imprimir(){
        for (int i = 0; i < avioes.size(); i++) {
            Aviao eTemp = avioes.get(i);
            eTemp.imprimeAtributos();
        }
    }
   
    
    public Aviao procura(int id) {
        for (int i = 0; i < avioes.size(); i++) {
            Aviao aviaoTemp = avioes.get(i);
            if (aviaoTemp.getId() == id) {
                return aviaoTemp;
            }
        }
        return null;
    }
    
    public void editar(int id, String marca, String modelo, int capacidade, int anoFabricacao) {
        Aviao temp = procura(id);
        if (temp != null) {
            temp.setMarca(marca);
            temp.setModelo(modelo);
            temp.setCapacidade(capacidade);
            temp.setAnoFabricacao(anoFabricacao);
        }
    }
    
}
