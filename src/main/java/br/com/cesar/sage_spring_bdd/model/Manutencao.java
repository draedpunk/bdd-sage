package br.com.cesar.sage_spring_bdd.model;

public class Manutencao {
    private final String data;
    private final String tipo;
    private final String descricao;

    public Manutencao(String data, String tipo, String descricao) {
        this.data = data;
        this.tipo = tipo;
        this.descricao = descricao;
    }

    public String getData() { return data; }
    public String getTipo() { return tipo; }
    public String getDescricao() { return descricao; }
}