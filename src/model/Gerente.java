package model;

/**
 * Representa um usuário com perfil Gerente.
 */
public class Gerente extends Usuario {

    public Gerente(String nome, String cpf, String email,
                   String cargo, String login, String senha) {
        super(nome, cpf, email, cargo, login, senha);
    }

    @Override
    public String getPerfil() {
        return "Gerente";
    }
}