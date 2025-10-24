package com.lucas.tarefa;

import java.util.ArrayList;
import java.util.List;

public class Lista {
    private String nome;
    private List<String> itens;

    public Lista(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public List<String> getLista() {
        return itens;
    }
}
