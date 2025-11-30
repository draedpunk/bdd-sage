package br.com.cesar.sage_spring_bdd.service;

import java.util.ArrayList;
import java.util.List;

import br.com.cesar.sage_spring_bdd.model.Equipamento;

public class EquipamentoService {

    private final List<Equipamento> equipamentos = new ArrayList<>();

    public void cadastrar(Equipamento eq) {
        equipamentos.add(eq);
    }

    public List<Equipamento> listarTodos() {
        return equipamentos;
    }

    public Equipamento buscarPorCodigo(String codigo) {
        return equipamentos.stream()
                .filter(eq -> eq.getCodigo().equalsIgnoreCase(codigo))
                .findFirst()
                .orElse(null);
    }

    public Equipamento buscarPorNome(String nome) {
        return equipamentos.stream()
                .filter(eq -> eq.getNome().equalsIgnoreCase(nome))
                .findFirst()
                .orElse(null);
    }

    public void limparBanco() {
        equipamentos.clear();
    }
}