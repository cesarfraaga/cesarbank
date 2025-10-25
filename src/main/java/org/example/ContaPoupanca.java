package org.example;

public class ContaPoupanca extends Conta {

    ContaPoupanca(int contaBancaria, String nome, String cpf, double saldo) {
        super(contaBancaria, nome, cpf, saldo);
    }

    @Override
    public void sacar(double valor) {

    }

    @Override
    public void depositar(double valor) {

    }

    @Override
    public void transferir(int contaDestino, double valor, Banco banco) {

    }

}
