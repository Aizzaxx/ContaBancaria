package dominio;

import java.util.Locale;

public class ContaBancaria {
    private String titular;
    private int numeroConta;
    private double saldo;

    // Não existe setSaldo(): o saldo só muda por depositar(), sacar() e transferir().

    public void setTitular(String titular) {
        if (titular == null || titular.trim().isEmpty()) {
            System.out.println("Erro: o titular não pode ser nulo, vazio ou conter apenas espaços.");
            return;
        }
        this.titular = titular;
    }

    public void setNumeroConta(int numeroConta) {
        if (numeroConta <= 0) {
            System.out.println("Erro: o número da conta precisa ser maior que zero.");
            return;
        }
        this.numeroConta = numeroConta;
    }

    public String getTitular() {
        return this.titular;
    }

    public int getNumeroConta() {
        return this.numeroConta;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public void depositar(double valor) {
        if (Double.isNaN(valor) || Double.isInfinite(valor)) {
            System.out.println("Erro: valor de depósito inválido (NaN ou infinito).");
            return;
        }
        if (valor <= 0) {
            System.out.println("Erro: o depósito precisa ser maior que zero.");
            return;
        }
        this.saldo += valor;
    }

    public void sacar(double valor) {
        if (Double.isNaN(valor) || Double.isInfinite(valor)) {
            System.out.println("Erro: valor de saque inválido (NaN ou infinito).");
            return;
        }
        if (valor <= 0) {
            System.out.println("Erro: o saque precisa ser maior que zero.");
            return;
        }
        if (valor > this.saldo) {
            System.out.println("Erro: saldo insuficiente para o saque.");
            return;
        }
        this.saldo -= valor;
    }

    public void exibirDados() {
        System.out.println("Titular: " + this.titular);
        System.out.println("Número da conta: " + this.numeroConta);
        System.out.println(String.format(Locale.forLanguageTag("pt-BR"), "Saldo: R$ %.2f", this.saldo));
    }

    // Desafio extra
    public void transferir(ContaBancaria destino, double valor) {
        if (destino == null) {
            System.out.println("Erro: a conta de destino não pode ser nula.");
            return;
        }
        if (Double.isNaN(valor) || Double.isInfinite(valor) || valor <= 0) {
            System.out.println("Erro: o valor da transferência precisa ser positivo e finito.");
            return;
        }
        if (valor > this.saldo) {
            System.out.println("Erro: saldo insuficiente para a transferência.");
            return;
        }
        this.saldo -= valor;
        destino.saldo += valor;
    }
}
