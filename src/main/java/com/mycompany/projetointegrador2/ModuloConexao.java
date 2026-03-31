package com.mycompany.projetointegrador2;
import java.sql.*;

public class ModuloConexao {
    public static Connection conector() {
        java.sql.Connection conexao = null;
        String driver = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/techflix_db";
        String user = "root"; // Coloque seu usuário do MySQL
        String password = "root"; // Coloque sua senha do MySQL

        try {
            Class.forName(driver);
            conexao = DriverManager.getConnection(url, user, password);
            return conexao;
        } catch (Exception e) {
            return null;
        }
    }
}