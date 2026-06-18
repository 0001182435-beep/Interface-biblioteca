package org.example.Dao;

import org.example.conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AutorDAO {
    public static void SalvarAutor( String nome) {
        String sql = "INSERT INTO autor (nome) VALUES (?)";
        try{
            Connection conexao = Conexao.conectar();
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setString(1,nome);

            stmt.executeUpdate();
            stmt.close();
            conexao.close();

        }catch (SQLException erro){
            erro.printStackTrace();
        }
    }
}