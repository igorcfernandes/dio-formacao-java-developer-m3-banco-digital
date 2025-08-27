package exceptions;

/**
 * Lançada quando um valor inválido (zero ou negativo) é fornecido para depósito ou saque.
 */
public class ValorInvalidoException extends Exception {
    public ValorInvalidoException(String mensagem) {
        super(mensagem);
    }
}
