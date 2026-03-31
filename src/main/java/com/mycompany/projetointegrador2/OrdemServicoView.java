package com.mycompany.projetointegrador2;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class OrdemServicoView extends JFrame {
    Connection conexao = null;
    PreparedStatement pst = null;
    
    JTextField txtCliente = new JTextField();
    JTextField txtEquip = new JTextField();
    JTextArea txtAreaDesc = new JTextArea();

    public OrdemServicoView() {
        conexao = ModuloConexao.conector();
        
        setTitle("Ordem de Serviço");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Tela de Ordem de Serviço", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBounds(0, 20, 700, 40);
        add(lblTitulo);

        addLabelAndField("Selecionar Cliente:", 80, txtCliente);
        addLabelAndField("Equipamento:", 130, txtEquip);

        JLabel lblDesc = new JLabel("Descrição de Problemas:");
        lblDesc.setBounds(50, 180, 200, 30);
        add(lblDesc);
        
        txtAreaDesc.setBackground(new Color(45, 50, 90));
        txtAreaDesc.setForeground(Color.WHITE);
        txtAreaDesc.setLineWrap(true);
        JScrollPane scroll = new JScrollPane(txtAreaDesc);
        scroll.setBounds(50, 210, 580, 150);
        add(scroll);

        JButton btnFinalizado = new JButton("Salvar e Finalizar");
        btnFinalizado.setBackground(new Color(92, 163, 62));
        btnFinalizado.setForeground(Color.WHITE);
        btnFinalizado.setBounds(480, 420, 150, 40);
        btnFinalizado.addActionListener(e -> salvarOS());
        add(btnFinalizado);
    }

    private void addLabelAndField(String text, int y, JTextField field) {
        JLabel label = new JLabel(text);
        label.setBounds(50, y, 150, 30);
        add(label);
        field.setBackground(new Color(45, 50, 90));
        field.setForeground(Color.WHITE);
        field.setBounds(200, y, 400, 30);
        add(field);
    }

    private void salvarOS() {
        String sql = "INSERT INTO ordens_servico(cliente_nome, equipamento, descricao_problema, status) VALUES(?,?,?,'Finalizado')";
        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, txtCliente.getText());
            pst.setString(2, txtEquip.getText());
            pst.setString(3, txtAreaDesc.getText());
            
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "O.S. salva no sistema!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}