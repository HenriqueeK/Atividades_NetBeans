/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ativavioes;

import apoio.Entrada;
import controller.ControlaAviao;
import model.Aviao;

/**
 *
 * @author henrique
 */
public class AtivAvioes {

    public static void main(String[] args) {
        
        ControlaAviao ca = new ControlaAviao();

        int opcao = 0;
        while (opcao != 99){
            opcao = Entrada.leiaInt("Escolha uma opção\n"
                    + "[1] Cadastrar um aviao\n"
                    + "[2] Exibir avioes cadastrados\n"
                    + "[3] Excluir aviao\n"
                    + "[4] Editar aviao\n"
                    + "[5] Excluir com método de objeto\n"
                    + "[99] Sair do sistema");
            
            if (opcao == 1){
                String marca = Entrada.leiaString("Digite a marca do Aviao");
                String modelo = Entrada.leiaString("Digite o modelo do aviao");
                int capacidade = Entrada.leiaInt("Digite a capacidade do aviao");
                int anoFabricacao = Entrada.leiaInt("Digite o ano de fabricacao");
                Aviao a = new Aviao(marca, modelo, capacidade, anoFabricacao);
                ca.salvar(a);
            } else if (opcao == 2){
                ca.imprimir();
            } else if (opcao == 3) {
                ca.imprimir();
                int id = Entrada.leiaInt("Informe o código que você deseja excluir");
                ca.excluir(id);
            } else if (opcao == 4) {
                ca.imprimir();
                int codigo = Entrada.leiaInt("Informe o código que você deseja editar");
                String marca = Entrada.leiaString("Digite a nova marca");
                String modelo = Entrada.leiaString("Digite o novo modelo");
                int capacidade = Entrada.leiaInt("Digite a capacidade nova");
                int anoFabricacao = Entrada.leiaInt("Digite o novo ano de fabricacao");
                ca.editar(codigo, marca, modelo, capacidade, anoFabricacao);
            } else if (opcao == 5) {
                int id = Entrada.leiaInt("Informe o código que você deseja editar");
                Aviao temp = ca.procura(id);
                if(temp != null){
                    ca.excluir(temp);
                }
            }
        }
        
        System.exit(0);
    }
}
