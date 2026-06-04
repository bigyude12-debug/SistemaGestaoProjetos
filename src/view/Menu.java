package view;

import java.util.Scanner;
import controller.UsuarioController;
import model.Administrador;
import model.Colaborador;
import model.Gerente;
import model.Usuario;
import controller.EquipeController;
import model.Equipe;
import controller.ProjetoController;
import model.Projeto;
import java.util.ArrayList;

public class Menu {
    private UsuarioController usuarioController = new UsuarioController();
    private EquipeController equipeController = new EquipeController();
    private ProjetoController projetoController = new ProjetoController();

    public void exibirMenu() {

        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {

            System.out.println("\n===== SISTEMA DE GESTÃO DE PROJETOS =====");
            System.out.println("1 - Cadastrar Usuário");
            System.out.println("2 - Listar Usuários");
            System.out.println("3 - Cadastrar Equipe");
            System.out.println("4 - Listar Equipes");
            System.out.println("5 - Cadastrar Projeto");
            System.out.println("6 - Listar Projetos");
            System.out.println("7 - Relatório Geral");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    scanner.nextLine();

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("CPF: ");
                    String cpf = scanner.nextLine();

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Cargo: ");
                    String cargo = scanner.nextLine();

                    System.out.print("Login: ");
                    String login = scanner.nextLine();

                    System.out.print("Senha: ");
                    String senha = scanner.nextLine();

                    System.out.println("\nPerfil:");
                    System.out.println("1 - Administrador");
                    System.out.println("2 - Gerente");
                    System.out.println("3 - Colaborador");

                    int perfil = scanner.nextInt();

                    Usuario usuario = null;

                    switch (perfil) {

                        case 1:
                            usuario = new Administrador(
                                    nome, cpf, email,
                                    cargo, login, senha);
                            break;

                        case 2:
                            usuario = new Gerente(
                                    nome, cpf, email,
                                    cargo, login, senha);
                            break;

                        case 3:
                            usuario = new Colaborador(
                                    nome, cpf, email,
                                    cargo, login, senha);
                            break;

                        default:
                            System.out.println("Perfil inválido.");
                            break;
                    }

                    if (usuario != null) {
                        usuarioController.adicionarUsuario(usuario);
                        System.out.println("Usuário cadastrado com sucesso!");
                    }

                    break;

                case 2:
                    if (usuarioController.listarUsuarios().isEmpty()) {

                        System.out.println("Nenhum usuário cadastrado.");

                    } else {

                        System.out.println("\n===== USUÁRIOS CADASTRADOS =====");

                        for (Usuario usuarioAtual :
                                usuarioController.listarUsuarios()) {

                            System.out.println(usuarioAtual);
                            System.out.println("---------------------------");
                        }
                    }

                    break;

                case 3:
                    scanner.nextLine();

                    System.out.print("Nome da equipe: ");
                    String nomeEquipe = scanner.nextLine();

                    System.out.print("Descrição da equipe: ");
                    String descricaoEquipe = scanner.nextLine();

                    Equipe equipe = new Equipe(nomeEquipe, descricaoEquipe);

                    if (usuarioController.listarUsuarios().isEmpty()) {

                        System.out.println("Nenhum usuário cadastrado para adicionar à equipe.");

                    } else {

                        System.out.println("\nUsuários disponíveis:");

                        for (int i = 0; i < usuarioController.listarUsuarios().size(); i++) {

                            Usuario usuarioAtual =
                                    usuarioController.listarUsuarios().get(i);

                            System.out.println(
                                    (i + 1) + " - " +
                                            usuarioAtual.getNome() +
                                            " (" + usuarioAtual.getPerfil() + ")");
                        }

                        System.out.println("Digite 0 para finalizar.");

                        while (true) {

                            System.out.print("Escolha o número do usuário: ");
                            int indice = scanner.nextInt();

                            if (indice == 0) {
                                break;
                            }

                            if (indice >= 1 &&
                                    indice <= usuarioController.listarUsuarios().size()) {

                                equipe.adicionarMembro(
                                        usuarioController
                                                .listarUsuarios()
                                                .get(indice - 1));

                                System.out.println("Membro adicionado!");
                            } else {
                                System.out.println("Opção inválida.");
                            }
                        }
                    }

                    equipeController.adicionarEquipe(equipe);

                    System.out.println("Equipe cadastrada com sucesso!");

                    break;

                case 4:
                    if (equipeController.listarEquipes().isEmpty()) {

                        System.out.println("Nenhuma equipe cadastrada.");

                    } else {

                        System.out.println("\n===== EQUIPES CADASTRADAS =====");

                        for (Equipe equipeAtual :
                                equipeController.listarEquipes()) {

                            System.out.println(equipeAtual);
                            System.out.println("---------------------------");
                        }
                    }

                    break;
                case 5:
                    scanner.nextLine();

                    System.out.print("Nome do projeto: ");
                    String nomeProjeto = scanner.nextLine();

                    System.out.print("Descrição: ");
                    String descricaoProjeto = scanner.nextLine();

                    System.out.print("Data de início: ");
                    String dataInicio = scanner.nextLine();

                    System.out.print("Data de término prevista: ");
                    String dataTermino = scanner.nextLine();

                    System.out.print("Status (Planejado, Em Andamento, Concluído, Cancelado): ");
                    String status = scanner.nextLine();

                    ArrayList<Gerente> gerentes = new ArrayList<>();

                    for (Usuario usuarioAtual : usuarioController.listarUsuarios()) {
                        if (usuarioAtual instanceof Gerente) {
                            gerentes.add((Gerente) usuarioAtual);
                        }
                    }

                    if (gerentes.isEmpty()) {
                        System.out.println("Nenhum gerente cadastrado.");
                        break;
                    }

                    System.out.println("\nGerentes disponíveis:");

                    for (int i = 0; i < gerentes.size(); i++) {
                        System.out.println((i + 1) + " - " + gerentes.get(i).getNome());
                    }

                    System.out.print("Escolha o gerente: ");
                    int opcaoGerente = scanner.nextInt();

                    Gerente gerenteResponsavel = gerentes.get(opcaoGerente - 1);

                    Projeto projeto = new Projeto(
                            nomeProjeto,
                            descricaoProjeto,
                            dataInicio,
                            dataTermino,
                            status,
                            gerenteResponsavel
                    );

                    if (!equipeController.listarEquipes().isEmpty()) {

                        System.out.println("\nEquipes disponíveis:");

                        for (int i = 0; i < equipeController.listarEquipes().size(); i++) {
                            System.out.println((i + 1) + " - " +
                                    equipeController.listarEquipes().get(i).getNome());
                        }

                        System.out.println("Digite 0 para finalizar.");

                        while (true) {

                            System.out.print("Escolha a equipe: ");
                            int indiceEquipe = scanner.nextInt();

                            if (indiceEquipe == 0) {
                                break;
                            }

                            if (indiceEquipe >= 1 &&
                                    indiceEquipe <= equipeController.listarEquipes().size()) {

                                projeto.adicionarEquipe(
                                        equipeController.listarEquipes().get(indiceEquipe - 1));

                                System.out.println("Equipe adicionada ao projeto!");
                            } else {
                                System.out.println("Opção inválida.");
                            }
                        }
                    }

                    projetoController.adicionarProjeto(projeto);

                    System.out.println("Projeto cadastrado com sucesso!");

                    break;

                case 6:
                    if (projetoController.listarProjetos().isEmpty()) {

                        System.out.println("Nenhum projeto cadastrado.");

                    } else {

                        System.out.println("\n===== PROJETOS CADASTRADOS =====");
                        System.out.println("\nPROJETO");

                        for (Projeto projetoAtual :
                                projetoController.listarProjetos()) {

                            System.out.println(projetoAtual);

                            if (!projetoAtual.getEquipes().isEmpty()) {

                                System.out.println("Equipes:");

                                for (Equipe equipeAtual :
                                        projetoAtual.getEquipes()) {

                                    System.out.println("- " + equipeAtual.getNome());
                                }
                            }

                            System.out.println("========================================");
                        }
                    }

                    break;

                case 7:

                    System.out.println("\n===== RELATÓRIO GERAL =====");

                    System.out.println("Total de usuários: "
                            + usuarioController.listarUsuarios().size());

                    System.out.println("Total de equipes: "
                            + equipeController.listarEquipes().size());

                    System.out.println("Total de projetos: "
                            + projetoController.listarProjetos().size());

                    int totalAdministradores = 0;
                    int totalGerentes = 0;
                    int totalColaboradores = 0;

                    for (Usuario usuarioRelatorio :
                            usuarioController.listarUsuarios()) {

                        if (usuarioRelatorio instanceof Administrador) {
                            totalAdministradores++;
                        } else if (usuarioRelatorio instanceof Gerente) {
                            totalGerentes++;
                        } else if (usuarioRelatorio instanceof Colaborador) {
                            totalColaboradores++;
                        }
                    }

                    System.out.println("\nPerfis cadastrados:");
                    System.out.println("Administradores: " + totalAdministradores);
                    System.out.println("Gerentes: " + totalGerentes);
                    System.out.println("Colaboradores: " + totalColaboradores);

                    System.out.println("\n============================");

                    break;

                case 0:
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}