package org.example.display;

import javax.swing.*;
import java.awt.*;

public class Display extends JFrame {
    public Display() {
        setTitle("Sitema biblioteca");
        setTitle("Controle de livros em estoque");

    setSize(600, 400);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    JPanel painel= new JPanel(new GridLayout(5,1,8,10));
    JLabel titulo= new JLabel("Sistema bibliotecário", SwingConstants.CENTER);
    titulo.setFont(new Font("Arial",Font.BOLD,26));

    JButton categoria= new JButton("Cadastrar categoria");
        categoria.addActionListener(e->{
           CategoriaDisplay categoriaDisplay= new CategoriaDisplay();
           categoriaDisplay.setVisible (true);
        });

        JButton autor= new JButton("Cadastrar Autor");
            autor.addActionListener(e->{
                AutorDisplay autorDisplay= new AutorDisplay();
                autorDisplay.setVisible (true);
        });

        JButton livro= new JButton("Cadastrar Livro");
            livro.addActionListener(e->{
                LivroDisplay livroDisplay= new LivroDisplay();
                livroDisplay.setVisible (true);
        });

        JButton estoque= new JButton("Verificar estoque");
            estoque.addActionListener(e->{
                EstoqueDisplay estoqueDisplay= new EstoqueDisplay();
                estoqueDisplay.setVisible (true);
        });

        painel.setBackground(Color.lightGray);
        categoria.setBackground(Color.pink);
        estoque.setBackground(Color.pink);
        livro.setBackground(Color.pink);
        autor.setBackground(Color.pink);




        categoria.setFont(new Font("Century Gothic", Font.ITALIC, 16));
        estoque.setFont(new Font("Century Gothic", Font.ITALIC, 16));
        livro.setFont(new Font("Century Gothic", Font.ITALIC, 16));
        autor.setFont(new Font("Century Gothic", Font.ITALIC, 16));


        painel.add(titulo);
        painel.add(categoria);
        painel.add(autor);
        painel.add(livro);
        painel.add(estoque);
        add(painel);

    }
}
