package org.example;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws SaldoInsuficienteException {
        Banco banco = new Banco();

        Conta conta1 = new ContaCorrente(1, "César Fraga da Silva", "123456", 0);
        Conta conta2 = new ContaCorrente(2, "Isaac Fraga da Silva", "654321", 0);
        Conta conta3 = new ContaPoupanca(3, "Davi Fraga da Silva", "223456", 0);
        Conta conta4 = new ContaPoupanca(4, "Elizabeth Fraga da Silva", "334321", 0);

        banco.adicionarConta(conta1);
        banco.adicionarConta(conta2);
        banco.adicionarConta(conta3);
        banco.adicionarConta(conta4);

        System.out.println("--------------CONTA CORRENTE-----------------");
        conta1.depositar(1000);
        System.out.println("Saldo da conta 1: " + conta1.getSaldo());

        conta1.sacar(1500);
        System.out.println("Saldo da conta 1: " + conta1.getSaldo());
        System.out.println("Saldo da conta 2: " + conta2.getSaldo());

        System.out.println("Transferindo da conta 1 para a conta 2...");
        conta1.transferir(2, 50, banco);

        System.out.println("Novo saldo da conta 1: " + conta1.getSaldo());
        System.out.println("Novo saldo da conta 2: " + conta2.getSaldo());
        System.out.println("----------------------------------------------\n");

        System.out.println("--------------CONTA POUPANÇA-----------------");
        conta3.depositar(1000);
        System.out.println("Saldo da conta 3: " + conta3.getSaldo());

        conta3.sacar(500);
        System.out.println("Saldo da conta 3: " + conta3.getSaldo());
        System.out.println("Saldo da conta 4: " + conta4.getSaldo());

        System.out.println("Transferindo da conta 3 para a conta 4...");
        conta3.transferir(4, 100, banco);

        System.out.println("Novo saldo da conta 3: " + conta3.getSaldo());
        System.out.println("Novo saldo da conta 4: " + conta4.getSaldo());

        for (Conta conta : banco.getContas()) {
            if (conta instanceof RendeJuros) {
                ((RendeJuros) conta).renderJuros();
            }
        }

        System.out.println("Saldo da conta 3 após rendimento: " + conta3.getSaldo());
        System.out.println("Saldo da conta 4 após rendimento: " + conta4.getSaldo());
        System.out.println("----------------------------------------------");

/*        Map<Integer, Funcionario> funcionarioMap = new HashMap<>();

        Funcionario funcionario = new Funcionario(1, "César Fraga", "123456");

        funcionarioMap.put(1, funcionario);

        System.out.println(funcionarioMap.get(1));*/


    }
}
