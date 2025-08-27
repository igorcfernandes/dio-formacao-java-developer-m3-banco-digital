package exceptions;

/**
 * Lançada quando uma agência é inválida ou nula.
 */
public class AgenciaInvalidaException extends Exception {
    public AgenciaInvalidaException(String mensagem) {
        super(mensagem);
    }
}
