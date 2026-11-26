package test;

import dominio.ContaBancaria;

public class ContaBancariaTest01 {
    public static void main(String[] args) {

        // criando as contas
        ContaBancaria contaBancaria01 = new ContaBancaria();
        contaBancaria01.setTitular("Bigode");
        contaBancaria01.setNumeroConta(123);

        ContaBancaria contaBancaria02 = new ContaBancaria();
        contaBancaria02.setTitular("ThaisRibs");
        contaBancaria02.setNumeroConta(456);

        // deposito e saque conta 01
        contaBancaria01.depositar(1000);
        contaBancaria01.sacar(350);

        // deposito conta 2
        contaBancaria02.depositar(500);

        // Teste de validação
        contaBancaria01.depositar(1200);
        contaBancaria01.sacar(100);
        contaBancaria01.depositar(10);
        contaBancaria01.sacar(1000);

        // NÃO COMPILA: saldo é private. Descomente só para ver o erro do Java.
        // contaBancaria01.saldo = 123;

        // dados contas
        System.out.println();
        contaBancaria01.exibirDados();
        System.out.println();
        contaBancaria02.exibirDados();
    }
}
