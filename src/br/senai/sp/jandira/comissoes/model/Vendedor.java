package br.senai.sp.jandira.comissoes.model;
import javax.sound.midi.Soundbank;
import java.sql.SQLOutput;
import java.util.Scanner;


public class Vendedor {
    String nomeVendedor;
    double totalDeVendas;
    double percentualDaComissao;
    double valorDaComissaoEmReais;
    int condicao;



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



    }

    public void calcularComissao(){
        if (totalDeVendas < 20000){
            percentualDaComissao = 5;


        }else {
            percentualDaComissao = 10;


        }

        valorDaComissaoEmReais = totalDeVendas * percentualDaComissao / 100;

        exibirResultados();

    }

    public void exibirResultados(){
        System.out.println("** R E S U L T A D O S ** ");
        System.out.println("--------------------------");
        System.out.println("VENDEDOR:" + nomeVendedor);
        System.out.println("TOTAL DE VENDAS: R$" + totalDeVendas);
        System.out.println("PERCENTUAL DA COMISSÃO: %" + percentualDaComissao + "%");
        System.out.println("VALOR DA COMISSÃO PAGA: R$" + valorDaComissaoEmReais);



        Scanner leitor =new Scanner(System.in);
        System.out.println("---------------------------------------");
        System.out.println("Calcular a comissão de outro vendedor? ");
        System.out.println("Digite 1 para SIM e 0 para SAIR");
        condicao = leitor.nextInt();

        if (condicao == 1){
            obterDados();
            calcularComissao();



        }else{
            System.out.println("Bye!");

        }







    }


}
