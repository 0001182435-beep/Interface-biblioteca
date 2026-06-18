package org.example.conexao;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    private static final String conn="jdbc:mysql://localhost:3306/db_biblioteca?user=root&password=root";
    public static Connection conectar(){
        try{
            Connection conexao= DriverManager.getConnection(conn);
            System.out.println("conectado");
            return conexao;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
