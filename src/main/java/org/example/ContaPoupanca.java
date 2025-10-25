package org.example;

public class ContaPoupanca extends Conta implements RendeJuros {

    ContaPoupanca(int contaBancaria, String nome, String cpf, double saldo) {
        super(contaBancaria, nome, cpf, saldo);
    }

    @Override
    public void depositar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor não pode ser menor ou igual a zero");
        }
        setSaldo(getSaldo() + valor);
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor não pode ser menor ou igual a zero");
        }
        if (valor > getSaldo()) { //Por ser conta corrente, pode existir o saldo do cheque especial, mas vou manter a lógica assim
            throw new IllegalArgumentException("O valor não pode ser maior do que o saldo atual. \n Saldo: " + getSaldo());
        }
        setSaldo(getSaldo() - valor);
    }

    @Override
    public void transferir(int contaBancaria, double valor, Banco banco) {
        Conta contaDestino = banco.buscarConta(contaBancaria);
        if (contaDestino == null) {
            throw new IllegalArgumentException("A conta bancária não existe");
        }
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor não pode ser menor ou igual a zero");
        }

        this.sacar(valor);
        contaDestino.depositar(valor);
    }

    @Override
    public void renderJuros() {

        double taxa = 0.005;
        if (getSaldo() > 0) {
            setSaldo(getSaldo() + getSaldo() * taxa);
        }
    }

}
