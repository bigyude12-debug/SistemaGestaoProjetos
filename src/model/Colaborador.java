package model;

/**
 * Representa um usuário com perfil Colaborador.
 */
public class Colaborador extends Usuario {

    public Colaborador(String nome, String cpf, String email,
                       String cargo, String login, String senha) {
        super(nome, cpf, email, cargo, login, senha);
    }

    @Override
    public String getPerfil() {
        return "Colaborador";
    }
}