

package com.mycompany.avaliacaoseis;

public class AvaliacaoSeis {

    public static void main(String[] args) {
        
        ContaBancaria cr = new ContaBancaria();
        
        cr.setTitular(Entrada.leiaString("Digite o titular da conta"));
        cr.setNumeroConta(Entrada.leiaInt("Digite o numero da conta"));
        cr.setSaldo(Entrada.leiaDouble("Digite o saldo em R$"));
        
        cr.imprimeAtributo();
        
        System.out.println("==============================");
        
        cr.sacar();
        
        System.out.println("================================");
        
        cr.imprimeAtributo();
        
        System.out.println("================================");
        
        cr.depositar();
        System.out.println("================================");
        cr.imprimeAtributo();
        
        System.exit(0);
    }
}
