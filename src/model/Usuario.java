package model;
/**
 * Classe abstrata que representa um usuário do sistema.
 * Serve como base para Administrador, Gerente e Colaborador.
 */

public abstract class Usuario {

    // Dados do usuário
    private String nome;
    private String cpf;
    private String email;
    private String cargo;
    private String login;
    private String senha;

    public Usuario(String nome, String cpf, String email,
                   String cargo, String login, String senha) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.cargo = cargo;
        this.login = login;
        this.senha = senha;
    }

    public abstract String getPerfil();

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
                "\nCPF: " + cpf +
                "\nEmail: " + email +
                "\nCargo: " + cargo +
                "\nPerfil: " + getPerfil();
    }
}