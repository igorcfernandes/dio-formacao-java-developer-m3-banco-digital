package model;

import exceptions.ClienteInvalidoException;
import util.FormatadorNumeros;


/**
 * Representa um Cliente do banco.
 * Cada cliente possui nome e CPF, que serão usados nas contas associadas.
 */
public class Cliente {

    private String nome;
    private String cpf;

    public Cliente(String nome, String cpf) throws ClienteInvalidoException {
        if (nome == null || nome.isEmpty()) {
            throw new ClienteInvalidoException("Nome do cliente não pode ser vazio.");
        }

        if (!FormatadorNumeros.validarCPF(cpf)) {
            throw new ClienteInvalidoException("CPF inválido.");
        }
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return FormatadorNumeros.formatarCPF(cpf);
    }
}