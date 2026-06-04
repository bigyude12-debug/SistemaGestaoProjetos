package model;

import java.util.ArrayList;

/**
 * Representa uma equipe de trabalho.
 * Uma equipe é composta por usuários.
 */

public class Equipe {

    private String nome;
    private String descricao;
    private ArrayList<Usuario> membros;

    public Equipe(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
        this.membros = new ArrayList<>();
    }

    public void adicionarMembro(Usuario usuario) {
        membros.add(usuario);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public ArrayList<Usuario> getMembros() {
        return membros;
    }

    @Override
    public String toString() {
        StringBuilder texto = new StringBuilder();

        texto.append("Equipe: ").append(nome)
                .append("\nDescrição: ").append(descricao)
                .append("\nMembros:\n");

        if (membros.isEmpty()) {
            texto.append("Nenhum membro cadastrado.");
        } else {
            for (Usuario usuario : membros) {
                texto.append("- ")
                        .append(usuario.getNome())
                        .append(" (")
                        .append(usuario.getPerfil())
                        .append(")\n");
            }
        }

        return texto.toString();
    }
}