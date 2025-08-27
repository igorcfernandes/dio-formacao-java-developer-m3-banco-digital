package service;

import model.Banco;
import util.FormatadorNumeros;

/**
 * Serviço auxiliar para operações relacionadas a bancos.
 */
public class BancoService {
    /**
     * Retorna o número do banco com formatação de 3 dígitos.
     * Ex: Banco nº 1 -> "001"
     */
    public static String getNumeroFormatado(Banco banco) {
        return FormatadorNumeros.formatarComZeros(banco.getNumero(), 3);
    }
}