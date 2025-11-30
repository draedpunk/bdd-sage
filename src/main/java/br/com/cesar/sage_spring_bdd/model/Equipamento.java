package br.com.cesar.sage_spring_bdd.model;

import java.util.List;

public class Equipamento {
    private final String codigo;
    private final String nome;
    private final String categoria;
    private final String status;
    private List<Manutencao> historico;

    public Equipamento(String codigo, String nome, String categoria, String status) {
        this.codigo = codigo;
        this.nome = nome;
        this.categoria = categoria;
        this.status = status;
    }

    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public String getCategoria() { return categoria; }
    public String getStatus() { return status; }
    public List<Manutencao> getHistorico() { return historico; }

    public void setHistorico(List<Manutencao> historico) {
        this.historico = historico;
    }
}