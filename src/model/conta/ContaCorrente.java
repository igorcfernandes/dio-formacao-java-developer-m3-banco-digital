package model.conta;

import model.Agencia;
import model.Cliente;

/**
 * Representa uma Conta Corrente.
 * Extende a classe Conta e apenas especializa o extrato.
 */
public class ContaCorrente extends Conta {

    public ContaCorrente(Agencia agencia, Cliente cliente) {
        super(agencia, cliente);
    }

    @Override
    public void imprimirExtrato() {
        imprimirExtratoBase("Conta Corrente");
    }
}
