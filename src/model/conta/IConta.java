package model.conta;

import exceptions.SaldoInsuficienteException;
import exceptions.ValorInvalidoException;

/**
 * Interface que define o contrato de uma conta bancária.
 * Toda conta deve permitir:
 * - Depositar
 * - Sacar
 * - Imprimir extrato
 */
public interface IConta {
    void depositar(double valor) throws ValorInvalidoException;
    void sacar(double valor) throws SaldoInsuficienteException, ValorInvalidoException;
    void imprimirExtrato();
}
