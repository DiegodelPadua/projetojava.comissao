package br.senai.sp.jandira.comissoes.model;
import javax.sound.midi.Soundbank;
import java.sql.SQLOutput;
import java.util.Scanner;


public class Vendedor {
    String nomeVendedor;
    double totalDeVendas;
    double percentualDaComissao;
    double valorDaComissaoEmReais;

    public void obterDados(){
        Scanner leitor =new Scanner(System.in);
        System.out.println("** Calculadora de Comissões **");
        System.out.println("----------------------");

        //Obtendo o nome do vendedor
        System.out.println("Qual o nome do vendedor? ");
        nomeVendedor = leitor.nextLine();

        //Obtendo o total de vendas do vendedor
        System.out.println("Qual o total de vendas do(a) vendedor(a) " + nomeVendedor + "?");
        totalDeVendas = leitor.nextDouble();

        calcularComissao();
        exibirResultados();


    }

    public void calcularComissao(){
        if (totalDeVendas < 20000){
            percentualDaComissao = 5;


        }else {
            percentualDaComissao = 10;


        }

        valorDaComissaoEmReais = totalDeVendas * percentualDaComissao / 100;


    }

    public void exibirResultados(){
        System.out.println("** R E S U L T A D O S ** ");
        System.out.println("--------------------------");
        System.out.println("VENDEDOR:" + nomeVendedor);
        System.out.println("TOTAL DE VENDAS: R$" + totalDeVendas);
        System.out.println("PERCENTUAL DA COMISSÃO: %" + percentualDaComissao + "%");
        System.out.println("VALOR DA COMISSÃO PAGA: R$" + valorDaComissaoEmReais);

    }
}
