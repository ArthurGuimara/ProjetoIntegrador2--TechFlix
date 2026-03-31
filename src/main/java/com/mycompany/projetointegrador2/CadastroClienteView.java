package com.mycompany.projetointegrador2;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class CadastroClienteView extends JFrame {
    Connection conexao = null;
    PreparedStatement pst = null;
    
    // Declarando os campos como variáveis da classe para o método acessar
    JTextField txtNome = new JTextField();
    JTextField txtCpf = new JTextField();

    public CadastroClienteView() {
        conexao = ModuloConexao.conector(); // Inicializa a conexão
        
        setTitle("Cadastro de Clientes");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("  Nome Completo:"));
        txtNome.setBackground(new Color(45, 50, 90));
        txtNome.setForeground(Color.WHITE);
        add(txtNome);

        add(new JLabel("  CPF/CNPJ:"));
        txtCpf.setBackground(new Color(45, 50, 90));
        txtCpf.setForeground(Color.WHITE);
        add(txtCpf);

        JButton btnSalvar = new JButton("Salvar Cliente");
        btnSalvar.setBackground(new Color(92, 163, 62));
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.addActionListener(e -> adicionar());
        add(btnSalvar);

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.addActionListener(e -> {
            new LoginView().setVisible(true);
            dispose();
        });
        add(btnVoltar);

        JButton btnProximo = new JButton("Ir para O.S.");
        btnProximo.addActionListener(e -> {
            new OrdemServicoView().setVisible(true);
            dispose();
        });
        add(btnProximo);
    }

    private void adicionar() {
        String sql = "INSERT INTO clientes(nome, cpf_cnpj) VALUES(?,?)";
        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, txtNome.getText());
            pst.setString(2, txtCpf.getText());
            
            if (txtNome.getText().isEmpty() || txtCpf.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Preencha todos os campos!");
            } else {
                int adicionado = pst.executeUpdate();
                if (adicionado > 0) {
                    JOptionPane.showMessageDialog(null, "Cliente cadastrado com sucesso!");
                    txtNome.setText(null);
                    txtCpf.setText(null);
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro no banco: " + e.getMessage());
        }
    }
}