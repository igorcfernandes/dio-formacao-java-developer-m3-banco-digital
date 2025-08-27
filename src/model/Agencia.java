package model;

import exceptions.AgenciaInvalidaException;

/**
 * Representa uma Agência de um banco.
 * Cada agência possui um número e está vinculada a um banco.
 */
public class Agencia {

    private final int numero;
    private final Banco banco;

    public Agencia(int numero, Banco banco) throws AgenciaInvalidaException {
        if (numero <= 0) {
            throw new AgenciaInvalidaException("Número da agência inválido.");
        }

        if (banco == null) {
            throw new AgenciaInvalidaException("Banco não pode ser nulo.");
        }
        this.numero = numero;
        this.banco = banco;
    }

    public int getNumero() {
        return numero;
    }

    public Banco getBanco() {
        return banco;
    }
}
