package org.example;

import java.util.logging.Logger;

public class ContaCorrente extends Conta {

    private static final Logger logger = Logger.getLogger(ContaCorrente.class.getName());

    Banco banco = new Banco();

    ContaCorrente(int contaBancaria, String nome, String cpf, double saldo) {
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
    public void sacar(double valor) throws SaldoInsuficienteException{
        logger.info("Tentando sacar R$" + valor + " da conta " + getContaBancaria());

        if (valor <= 0) {
            logger.warning("Tentativa de saque com valor inválido: " + valor);
            throw new SaldoInsuficienteException("O valor não pode ser menor ou igual a zero");
        }
        if (valor > getSaldo()) { //Por ser conta corrente, pode existir o saldo do cheque especial, mas vou manter a lógica assim
            logger.warning("Tentativa de saque maior que o saldo. Saldo: " + getSaldo() + ", Valor: " + valor);
            throw new IllegalArgumentException("O valor não pode ser maior do que o saldo atual. \n Saldo: " + getSaldo());
        }
        setSaldo(getSaldo() - valor);
    }

    @Override
    public void transferir(int contaBancaria, double valor, Banco banco) throws SaldoInsuficienteException{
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

}
