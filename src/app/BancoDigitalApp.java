package app;

import exceptions.AgenciaInvalidaException;
import exceptions.ClienteInvalidoException;
import exceptions.ContaInexistenteException;
import exceptions.SaldoInsuficienteException;
import exceptions.ValorInvalidoException;
import model.Agencia;
import model.Banco;
import model.Cliente;
import model.conta.Conta;
import model.conta.ContaCorrente;
import model.conta.ContaPoupanca;
import service.ContaService;

public class BancoDigitalApp {

    public static void main(String[] args) throws
            ClienteInvalidoException,
            AgenciaInvalidaException,
            SaldoInsuficienteException,
            ContaInexistenteException,
            ValorInvalidoException {
        // Cria banco e agência
        Banco banco = new Banco("Meu Banco S.A.", 22);
        Agencia agencia = new Agencia(111, banco);

        // Cria cliente
        Cliente cliente = new Cliente("Maria das Tantas", "47539352051");

        // Cria contas (polimorfismo)
        Conta contaCorrente = new ContaCorrente(agencia, cliente);
        Conta contaPoupanca = new ContaPoupanca(agencia, cliente);

        // Realiza depósito inicial
        contaCorrente.depositar(1000);

        // Serviço de transferência
        ContaService contaService = new ContaService();
        contaService.transferir(contaCorrente, contaPoupanca, 200);

        // Exibe extratos
        System.out.println();
        contaCorrente.imprimirExtrato();
        System.out.println();
        contaPoupanca.imprimirExtrato();
    }
}