/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.estudoindependete1;

/**
 *
 * @author henrique
 */
public class EstudoIndependete1 {

    public static void main(String[] args) {
        
        int questao = Entrada.leiaInt("Digite a questão");
        
        if(questao == 1){
            int anoAtual = Entrada.leiaInt("Digite o ano atual");
            int anoNascimento = Entrada.leiaInt("Digite a data de nascimento");
            if (anoAtual - anoNascimento >= 18){
                System.out.println("Você pode votar");
            } else {
                System.out.println("Voce nao pode votar");
            }
            
        }else if(questao == 2){
            int ano = Entrada.leiaInt("Digite quantos anos voce tem");
            int mes = Entrada.leiaInt("E quantos meses?");
            int dia = Entrada.leiaInt("Quantos dias?");
            
            ano = ano * 365;
            mes = mes * 30;
            
            int total = ano+mes+dia;
            
            System.out.println(total);
        }
        
        else if(questao == 3){
            int numeroBananas = Entrada.leiaInt("Digite quantas bananas voce comprou");
            double preco;
            if(numeroBananas < 12){
                preco = numeroBananas * 2.5;
                System.out.println(preco);
            }else{
                preco = numeroBananas * 2;
                System.out.println(preco);
            }
        }
        
        else if(questao == 4){
            int a = Entrada.leiaInt("Digite o primeiro valor");
            int b = Entrada.leiaInt("Digite o segundo valor");
            int c = Entrada.leiaInt("Digite o terceiro valor");

            if(a < b && b < c){
                System.out.println(a + ", " + b + ", " + c);
            } else if(a < c && c < b){
                System.out.println(a + ", " + c + ", " + b);
            } else if(b < a && a < c){
                System.out.println(b + ", " + a + ", " + c);
            } else if(b < c && c < a){
                System.out.println(b + ", " + c + ", " + a);
            } else if(c < a && a < b){
                System.out.println(c + ", " + a + ", " + b);
            } else {
                System.out.println(c + ", " + b + ", " + a);
            }   
            
        }
        
        else if(questao == 5){
            int codigo = 1234;
            int senha = 9999;
            
            int verificacaoCodigo = Entrada.leiaInt("Digite o codigo");
            int verificacaoSenha = Entrada.leiaInt("Digite a senha");
            
            if (verificacaoCodigo == codigo && verificacaoSenha == senha){
                System.out.println("Acesso permitido");
            }else{
                System.out.println("Acesso negado");
            }
            
        }
        
        else if(questao == 6){
            double n1 = Entrada.leiaDouble("Digite a primeira nota");
            double n2 = Entrada.leiaDouble("Digite a segunda nota");
            double n3 = Entrada.leiaDouble("Digite a terceira nota");
            
            double media = (n1+n2+n3)/3;
            
            if(media >= 7){
                System.out.println("Aprovado");
            } else {
                System.out.println("Reprovado");
            }
        }
        
        else if(questao ==7){
            int n = Entrada.leiaInt("Digite um numero");
            if(n % 2 == 0){
                System.out.println("É par");
            }else{
                System.out.println("É impar");
            }
            
        }
        
        else if(questao == 8){
            
            int horasMes = Entrada.leiaInt("Quantidade de horas mensal:");
            double salarioHora = Entrada.leiaDouble("Digite o salario por hora");
            double salario;
            
            if(horasMes > 160){
                
                int horaExtra = horasMes - 160;
                salario = (160 * salarioHora) + (horaExtra * salarioHora * 1.5);
                
            }
            else{
                
               salario = horasMes * salarioHora;
                
            } 
            
            System.out.println("Salário: " + salario);
           
        }
        
        else if(questao == 9){
            
            String produto = Entrada.leiaString("Digite o nome do produto");
            int quantidade = Entrada.leiaInt("Digite a quantidade adquirida");
            double preco = Entrada.leiaDouble("Digite o preco");
            double desconto = 0;
            double valorTotal = 0;
            double total;
            
            total = quantidade * preco;
            
            if(quantidade <= 5 ){
                desconto = total * 0.02;
                
                valorTotal = total - desconto;
                
            }
            else if (quantidade > 5 && quantidade <= 10){
                desconto = total * 0.03;
                valorTotal = total - desconto;
            }
            else{
                desconto = total * 0.05;
                valorTotal = total - desconto;
            }
            
            System.out.println(produto);
            System.out.println(quantidade);
            System.out.println(total);
            System.out.println(desconto);
            System.out.println("Total a pagar: " + valorTotal);
                
            }
        
        else if(questao == 10){
            
            int numero1 = Entrada.leiaInt("Digite um numero");
            int numero2 = Entrada.leiaInt("Digite mais um numero");
            
            int soma = numero1 + numero2;
            
            if(soma > 20){
                
                soma = soma + 8;
                System.out.println(soma);
            } else {
                soma = soma - 5;
                System.out.println(soma);
            }
                
            
        
        }
        
        System.exit(0);

    } 
            
    
    
}
