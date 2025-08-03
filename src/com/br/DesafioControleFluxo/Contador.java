package com.br.DesafioControleFluxo;

import com.br.ExceptionsContador.ParametrosInvalidosExceptions;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Contador {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o primeiro valor");
        int primeiroValor = scanner.nextInt();
        System.out.println("Digite o segundo valor");
        int segundValor = scanner.nextInt();

        try{
        contar(primeiroValor, segundValor);
        //catch (<classe_da_exception> <nome_erro>)
        } catch (ParametrosInvalidosExceptions erro){
            System.out.println(erro.getMessage());
        }
    }

    static void contar(int primeiroValor, int segundoValor) throws ParametrosInvalidosExceptions {
        int rangeValores = primeiroValor - segundoValor;

        if (primeiroValor <= segundoValor){
            throw new ParametrosInvalidosExceptions("Parâmetros Inválidos, o 1° valor precisa ser maior que o 2°");
        }else {
            for (int index = 0; index < rangeValores; index++) {
                System.out.println("Imprimindo o número " + (index + 1));
            }
        }
    }
}