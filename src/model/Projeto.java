package model;

import java.util.ArrayList;

/**
 * Representa um projeto da empresa.
 * Cada projeto possui um gerente responsável
 * e pode conter várias equipes.
 */

public class Projeto {

    private String nome;
    private String descricao;
    private String dataInicio;
    private String dataTerminoPrevista;
    private String status;

    private Gerente gerenteResponsavel;

    private ArrayList<Equipe> equipes;

    public Projeto(String nome,
                   String descricao,
                   String dataInicio,
                   String dataTerminoPrevista,
                   String status,
                   Gerente gerenteResponsavel) {

        this.nome = nome;
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dataTerminoPrevista = dataTerminoPrevista;
        this.status = status;
        this.gerenteResponsavel = gerenteResponsavel;

        this.equipes = new ArrayList<>();
    }

    public void adicionarEquipe(Equipe equipe) {
        equipes.add(equipe);
    }

    public String getNome() {
        return nome;
    }

    public String getStatus() {
        return status;
    }

    public ArrayList<Equipe> getEquipes() {
        return equipes;
    }

    public Gerente getGerenteResponsavel() {
        return gerenteResponsavel;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return "Projeto: " + nome +
                "\nDescrição: " + descricao +
                "\nData Início: " + dataInicio +
                "\nData Término Prevista: " + dataTerminoPrevista +
                "\nStatus: " + status +
                "\nGerente Responsável: " + gerenteResponsavel.getNome();
    }
}

