package com.mycompany.projetointegrador2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class LoginView extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtSenha;

    public LoginView() {
        setTitle("TechFlix Manager - Login");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setLayout(new GridBagLayout()); // Para centralizar os itens

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Título
        JLabel lblTitulo = new JLabel("TechFlix Manager", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(lblTitulo, gbc);

        // Usuário
        gbc.gridwidth = 1; gbc.gridy = 1;
        add(new JLabel("Usuário:"), gbc);
        txtUsuario = new JTextField(15);
        txtUsuario.setBackground(new Color(45, 50, 90));
        txtUsuario.setForeground(Color.WHITE);
        gbc.gridx = 1;
        add(txtUsuario, gbc);

        // Senha
        gbc.gridx = 0; gbc.gridy = 2;
        add(new JLabel("Senha:"), gbc);
        txtSenha = new JPasswordField(15);
        txtSenha.setBackground(new Color(45, 50, 90));
        txtSenha.setForeground(Color.WHITE);
        gbc.gridx = 1;
        add(txtSenha, gbc);

        // Botões
        JButton btnSair = new JButton("Sair");
        btnSair.setBackground(new Color(120, 50, 50));
        btnSair.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 3;
        add(btnSair, gbc);

        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.setBackground(new Color(92, 163, 62));
        btnEntrar.setForeground(Color.WHITE);
        gbc.gridx = 1;
        add(btnEntrar, gbc);

        // Ação do Botão Entrar (Navegação)
        btnEntrar.addActionListener(e -> {
            new CadastroClienteView().setVisible(true);
            dispose();
        });
        
        btnSair.addActionListener(e -> System.exit(0));
    }
}