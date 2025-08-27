package model.conta;

import exceptions.SaldoInsuficienteException;
import exceptions.ValorInvalidoException;
import model.Agencia;
import model.Cliente;
import service.BancoService;
import util.FormatadorNumeros;

/**
 * Classe abstrata que representa uma Conta bancária genérica.
 * Implementa regras comuns a todas as contas:
 * - Controle de saldo
 * - Depósitos e saques
 * - Impressão de extrato
 */
public abstract class Conta implements IConta {

    // gera número único para cada conta
    private static int sequencial = 1;

    private double saldo;
    protected final int numero;
    protected final Agencia agencia;
    protected final Cliente cliente;

    public Conta(Agencia agencia, Cliente cliente) {
        if (agencia == null || cliente == null) {
            throw new IllegalArgumentException("Agência e Cliente não podem ser nulos.");
        }

        this.numero = sequencial++;
        this.agencia = agencia;
        this.cliente = cliente;
        this.saldo = 0.0;
    }

    public int getNumero() {
        return numero;
    }

    public Agencia getAgencia() {
        return agencia;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getSaldo() {
        return saldo;
    }

    @Override
    public void depositar(double valor) throws ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException("O valor do depósito deve ser positivo.");
        }

        saldo += valor;
    }

    @Override
    public void sacar(double valor) throws SaldoInsuficienteException, ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException("O valor do saque deve ser positivo.");
        }

        if (saldo < valor) {
            throw new SaldoInsuficienteException("Saldo insuficiente.");
        }

        saldo -= valor;
    }

    /**
     * Método comum de impressão de extrato.
     * Usado por ContaCorrente e ContaPoupanca.
     */
    protected void imprimirExtratoBase(String tipoConta) {
        String numeroBancoFormatado = BancoService.getNumeroFormatado(agencia.getBanco());
        String nomeBanco = agencia.getBanco().getNome();
        String saldoFormatado = FormatadorNumeros.formatarValorMonetario(saldo);

        System.out.println("Extrato da " + tipoConta);
        System.out.println("  Banco: " + numeroBancoFormatado + " - " + nomeBanco);
        System.out.println("  Agência: " + agencia.getNumero());
        System.out.println("  Número da conta: " + numero);
        System.out.println("  Cliente: " + cliente.getNome());
        System.out.println("  CPF: " + cliente.getCpf());
        System.out.println("  Saldo: " + saldoFormatado);
    }

    public abstract void imprimirExtrato();
}