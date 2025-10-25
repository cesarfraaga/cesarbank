package org.example;

public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco();

        Conta conta1 = new ContaCorrente(1, "César Fraga da Silva", "123456", 0);
        Conta conta2 = new ContaCorrente(2, "Isaac Fraga da Silva", "654321", 0);

        banco.adicionarConta(conta1);
        banco.adicionarConta(conta2);

        conta1.depositar(1000);
        System.out.println("Saldo da conta 1: " + conta1.getSaldo());
        conta1.sacar(500);
        System.out.println("Saldo da conta 1: " + conta1.getSaldo());
        //conta1.sacar(501);
        System.out.println("Saldo da conta 2: " + conta2.getSaldo());
        System.out.println("Transferindo da conta 1 para a conta 2...");
        conta1.transferir(2, 50, banco);
        System.out.println("Novo saldo da conta 2: " + conta2.getSaldo());
        System.out.println("Novo saldo da conta 1: " + conta1.getSaldo());
    }
}