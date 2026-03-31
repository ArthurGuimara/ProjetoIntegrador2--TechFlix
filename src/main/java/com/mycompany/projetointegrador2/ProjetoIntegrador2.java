package com.mycompany.projetointegrador2;

import javax.swing.SwingUtilities;

public class ProjetoIntegrador2 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Se o arquivo da tela de login for LoginView.java, chamamos ela aqui
            new LoginView().setVisible(true);
        });
    }
}