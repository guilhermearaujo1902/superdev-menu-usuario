package main;

import controller.UsuarioController;
import model.Usuario;

import javax.swing.*;

public class MenuUsuario {

    public static void main(String[] args) {

        UsuarioController usuarioController = new UsuarioController();

        StringBuilder menuPrincipal = new StringBuilder();
        menuPrincipal.append("*************************");
        menuPrincipal.append("     Tela de Login       ");
        menuPrincipal.append("\n");
        menuPrincipal.append("[1] Login");
        menuPrincipal.append("[2] Cadastrar");
        menuPrincipal.append("[0] Sair");
        menuPrincipal.append("\n");
        menuPrincipal.append("*************************");
        menuPrincipal.append("Escolha uma opção");

        int opcaoMenuPrincipal = Integer.parseInt(JOptionPane.showInputDialog(menuPrincipal));

        switch (opcaoMenuPrincipal) {
            case 1:
                JOptionPane.showMessageDialog(null ,"Falta implementar");
                break;
            case 2:
                String nome = JOptionPane.showInputDialog("Digite o nome");
                String email = JOptionPane.showInputDialog("Digite o email");
                String senha = JOptionPane.showInputDialog("Digite a senha");

                Usuario novoUsuario = new Usuario();
                novoUsuario.setNome(nome);
                novoUsuario.setEmail(email);
                novoUsuario.setSenha(senha);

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
