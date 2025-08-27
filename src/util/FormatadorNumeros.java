package util;

import java.text.NumberFormat;
import java.util.Locale;

/**
 * Classe utilitária para formatação de números e valores monetários.
 *
 * Contém métodos estáticos para:
 * - Adicionar zeros à esquerda em números inteiros
 * - Formatar valores monetários no padrão brasileiro
 * - Formatar CPFs informados apenas como números
 */
public class FormatadorNumeros {

    /**
     * Formata um número inteiro preenchendo com zeros à esquerda até atingir o tamanho desejado.
     * Exemplo: formatarComZeros(5, 3) -> "005"
     *
     * @param numero O número a ser formatado
     * @param tamanho O tamanho final da string, incluindo os zeros à esquerda
     * @return String representando o número com zeros à esquerda
     */
    public static String formatarComZeros(int numero, int tamanho) {
        return String.format("%0" + tamanho + "d", numero);
    }

    /**
     * Formata um valor decimal como moeda no padrão brasileiro (R$).
     * Exemplo: formatarValorMonetario(1234.56) -> "R$ 1.234,56"
     *
     * @param valor O valor numérico a ser formatado
     * @return String representando o valor formatado como moeda brasileira
     */
    public static String formatarValorMonetario(double valor) {
        NumberFormat formato = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return formato.format(valor);
    }

    /**
     * Formata uma string de CPF adicionando os pontos e o traço.
     * Exemplo: formatarCPF("12345678900") -> "123.456.789-00"
     *
     * @param cpfNumeros String contendo apenas os números do CPF (11 dígitos)
     * @return String do CPF formatado no padrão brasileiro
     */
    public static String formatarCPF(String cpfNumeros) {
        return cpfNumeros.substring(0, 3) + "." +
                cpfNumeros.substring(3, 6) + "." +
                cpfNumeros.substring(6, 9) + "-" +
                cpfNumeros.substring(9, 11);
    }

    /**
     * Valida um CPF no padrão brasileiro, incluindo os dígitos verificadores.
     *
     * O CPF deve conter exatamente 11 números. O método verifica se todos os
     * dígitos não são iguais (ex.: "11111111111" é inválido) e calcula os
     * dois dígitos verificadores para confirmar se o CPF é válido.
     *
     * @param cpf String contendo apenas os números do CPF (11 dígitos)
     * @return true se o CPF for válido, false caso contrário
     */
    public static boolean validarCPF(String cpf) {
        if (cpf == null || cpf.length() != 11 || !cpf.chars().allMatch(Character::isDigit)) {
            return false;
        }

        // Verifica se todos os dígitos são iguais
        if (cpf.chars().distinct().count() == 1) return false;

        try {
            int[] numeros = cpf.chars().map(c -> c - '0').toArray();

            // Calcula primeiro dígito verificador
            int soma1 = 0;
            for (int i = 0; i < 9; i++) {
                soma1 += numeros[i] * (10 - i);
            }
            int digito1 = soma1 % 11 < 2 ? 0 : 11 - (soma1 % 11);

            // Calcula segundo dígito verificador
            int soma2 = 0;
            for (int i = 0; i < 10; i++) {
                soma2 += numeros[i] * (11 - i);
            }
            int digito2 = soma2 % 11 < 2 ? 0 : 11 - (soma2 % 11);

            return digito1 == numeros[9] && digito2 == numeros[10];
        } catch (Exception e) {
            return false;
        }
    }
}