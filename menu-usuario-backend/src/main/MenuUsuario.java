package main;

import controller.UsuarioController;
import model.Usuario;

import javax.swing.*;

public class MenuUsuario {

    public static void main(String[] args) {

        UsuarioController usuarioController = new UsuarioController();

        StringBuilder menuPrincipal = new StringBuilder();
        menuPrincipal.append("**************************");
        menuPrincipal.append("\n     Tela de Login       ");
        menuPrincipal.append("\n");
        menuPrincipal.append("\n[1] Login");
        menuPrincipal.append("\n[2] Cadastrar");
        menuPrincipal.append("\n[0] Sair");
        menuPrincipal.append("\n");
        menuPrincipal.append("**************************");
        menuPrincipal.append("\nEscolha uma opção");

        int opcaoMenuPrincipal = Integer.parseInt(JOptionPane.showInputDialog(menuPrincipal));

        switch (opcaoMenuPrincipal) {
            case 1:
                String email = JOptionPane.showInputDialog("Digite o email");
                String senha = JOptionPane.showInputDialog("Digite a senha");

                Usuario usuarioLogado = usuarioController.realizarLogin(email, senha);

                if (usuarioLogado == null) {
                    JOptionPane.showMessageDialog(null, "Email ou senha incorretos ...");
                } else {
                    JOptionPane.showMessageDialog(null, "Login realizado com sucesso!!!!");
                }
                break;
            case 2:
                String novoNome = JOptionPane.showInputDialog("Digite o nome");
                String novoEmail = JOptionPane.showInputDialog("Digite o email");
                String novaSenha = JOptionPane.showInputDialog("Digite a senha");

                Usuario novoUsuario = new Usuario();
                novoUsuario.setNome(novoNome);
                novoUsuario.setEmail(novoEmail);
                novoUsuario.setSenha(novaSenha);

                if (usuarioController.cadastrar(novoUsuario) == true) {
                    JOptionPane.showMessageDialog(null, "Usuário cadastrado com sucesso!");
                } else {
                    JOptionPane.showMessageDialog(null, "Problemas ao cadastrar usuário...");
                }
                break;
            case 0:
                JOptionPane.showMessageDialog(null, "Saindo do sistema ....");
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opção inválida!");
        }

    }

}
