package org.example.Dao;

import org.example.conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LivroDAO {
    public static void salvarLivro(String titulo, String editora, String isbn, int anoPublicacao,int idAutor, int idCategoria) {

        String sql = "INSERT INTO livro (titulo,editora,ISBN,ano_publicacao,id_autor,id_categoria) VALUES (?,?,?,?,?,?)";

        try{
            Connection conexao = Conexao.conectar();
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setString(1, titulo);
            stmt.setString(2, editora);
            stmt.setString(3, isbn);
            stmt.setInt(4, anoPublicacao);
            stmt.setInt(5, idAutor);
            stmt.setInt(6, idCategoria);

            System.out.println("Dados cadastrados! Título: " + titulo+ "Editora"+editora+"ISBN"+isbn+
                    "Ano Publicacao"+anoPublicacao+"idAutor"+idAutor+"idCategoria"+idCategoria);

            stmt.executeUpdate();
            stmt.close();
            conexao.close();

        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}


