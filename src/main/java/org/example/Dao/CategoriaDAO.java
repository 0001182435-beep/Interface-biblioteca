package org.example.Dao;

import org.example.conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CategoriaDAO {
    public void SalvarCategoria( String classificacao){
        String sql = "insert into categoria (classificacao) values (?)";

    try{
        Connection conexao= Conexao.conectar();
        PreparedStatement stmt= conexao.prepareStatement(sql);
        stmt.setString(1,classificacao);

        stmt.executeUpdate();
        stmt.close();
        conexao.close();
    }

    catch (SQLException erro){
        erro.printStackTrace();
        }
    }
}
