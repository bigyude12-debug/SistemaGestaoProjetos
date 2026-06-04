SISTEMA DE GESTAO DE PROJETOS E EQUIPES
----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
Sistema desenvolvido em Java para gerenciamento de projetos, equipes e usuários, utilizando os conceitos de Programação Orientada a Objetos (POO) e a arquitetura MVC (Model-View-Controller).

O sistema permite o cadastro de usuários com diferentes perfis, criação de equipes, gerenciamento de projetos e emissão de relatórios gerais.

Funcionalidades
---------------

---Usuários----

<Cadastro de usuários
>Perfis:
   +Administrador
   +Gerente
   +Colaborador
<Listagem de usuários cadastrados

---Equipes---

<Cadastro de equipes
<Associação de usuários às equipes
<Listagem de equipes e seus membros

---Projetos---

<Cadastro de projetos
<Definição de gerente responsável
<Associação de equipes aos projetos
<Listagem de projetos cadastrados

---Relatórios---

<Quantidade total de usuários
<Quantidade total de equipes
<Quantidade total de projetos
<Quantidade de usuários por perfil

---Conceitos Aplicados---

___Programação Orientada a Objetos (POO)___

<Abstração
<Encapsulamento
<Herança
<Polimorfismo

---Estruturas Utilizadas---

<ArrayList
<Relacionamento entre classes
<Classes abstratas

---Arquitetura---
+MVC (Model-View-Controller)

___Estrutura do Projeto___

src

├── model

│ ├── Usuario.java

│ ├── Administrador.java

│ ├── Gerente.java

│ ├── Colaborador.java

│ ├── Equipe.java

│ └── Projeto.java

│

├── controller

│ ├── UsuarioController.java

│ ├── EquipeController.java

│ └── ProjetoController.java

│

├── view

│ └── Menu.java

│

└── Main.java

*Tecnologias Utilizadas
*Java
*IntelliJ IDEA
*Git
*GitHub

___Autor___

Yude Brandão

Projeto acadêmico desenvolvido para a disciplina de Programação Orientada a Objetos.
