package model;

/**
 * Representa um Banco.
 * Possui um número (código identificador do banco) e um nome.
 */
public class Banco {

    private String nome;
    private final int numero;

    public Banco(String nome, int numero) {
        this.nome = nome;
        this.numero = numero;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNumero() {
        return numero;
    }
}