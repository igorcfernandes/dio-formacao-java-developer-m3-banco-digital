package exceptions;

/**
 * Lançada quando a conta de origem ou destino não existe em uma operação.
 */
public class ContaInexistenteException extends Exception {
    public ContaInexistenteException(String mensagem) {
        super(mensagem);
    }
}
