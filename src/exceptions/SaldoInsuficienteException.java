package exceptions;

/**
 * Lançada quando o saldo da conta é insuficiente para realizar uma operação.
 */
public class SaldoInsuficienteException extends Exception {

    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}
