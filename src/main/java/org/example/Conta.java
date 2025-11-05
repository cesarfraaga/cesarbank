package org.example;

public abstract class Conta {

    private int contaBancaria;
    private String nome;
    private String cpf;
    private double saldo;

    Conta(int contaBancaria, String nome, String cpf, double saldo) {
        this.contaBancaria = contaBancaria;
        this.nome = nome;
        this.cpf = cpf;
        this.saldo = saldo;
    }

    public abstract void sacar(double valor) throws SaldoInsuficienteException;

    public abstract void depositar(double valor);

    public abstract void transferir(int contaDestino, double valor, Banco banco) throws SaldoInsuficienteException;

    public String getNome() {
        return nome;
    }

    public String getCPF() {
        return cpf;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getContaBancaria() {
        return contaBancaria;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}
