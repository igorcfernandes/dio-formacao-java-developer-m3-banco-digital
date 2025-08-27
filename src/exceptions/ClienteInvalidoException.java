package exceptions;

/**
 * Lançada quando um cliente é inválido ou nulo.
 */
public class ClienteInvalidoException extends Exception {
    public ClienteInvalidoException(String mensagem) {
        super(mensagem);
    }
}
