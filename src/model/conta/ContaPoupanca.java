package model.conta;

import model.Agencia;
import model.Cliente;

/**
 * Representa uma Conta Poupança.
 * Extende a classe Conta e apenas especializa o extrato.
 */
public class ContaPoupanca extends Conta {

    public ContaPoupanca(Agencia agencia, Cliente cliente) {
        super(agencia, cliente);
    }

    @Override
    public void imprimirExtrato() {
        imprimirExtratoBase("Conta Poupança");
    }
}