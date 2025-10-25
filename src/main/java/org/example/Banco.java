package org.example;

import java.util.ArrayList;
import java.util.List;

public class Banco {
    private List<Conta> contas = new ArrayList<>();

    public void adicionarConta(Conta conta) {
        contas.add(conta);
    }

    public Conta buscarConta(int numeroConta) {
        for (Conta c : contas) {
            if (c.getContaBancaria() == numeroConta) {
                return c;
            }
        }
        return null;
    }

    public List<Conta> getContas() {
        return contas;
    }
}
