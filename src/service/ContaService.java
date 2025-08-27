package service;

import exceptions.ContaInexistenteException;
import exceptions.SaldoInsuficienteException;
import exceptions.ValorInvalidoException;
import model.conta.Conta;

public class ContaService {
    public void transferir(Conta origem, Conta destino, double valor) throws
            SaldoInsuficienteException,
            ValorInvalidoException,
            ContaInexistenteException {
        if (origem == null || destino == null) {
            throw new ContaInexistenteException("Conta de origem ou destino não existe.");
        }

        origem.sacar(valor);
        destino.depositar(valor);
    }
}