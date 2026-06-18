package org.example.display;

import org.example.Dao.AutorDAO;
import javax.swing.*;
import java.awt.*;

public class AutorDisplay extends JFrame {
    public AutorDisplay() {
        setTitle("Cadastrar autor");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);


        JPanel painel = new JPanel();
        painel.setLayout(new GridLayout(3, 2, 10, 10));

        JLabel lblNome = new JLabel("nome");
        JTextField txtNome = new JTextField();
        JButton btnSalvar = new JButton("Cadastrar");
        btnSalvar.addActionListener(e ->{
            //JOptionPane.showMessageDialog(null, "Botão clicado");
        });

        btnSalvar.addActionListener(e ->{
                    String nome = txtNome.getText();
                    if(nome.isEmpty()){
                        JOptionPane.showMessageDialog(null,"Digite um autor");
                    }
                    else{
                        AutorDAO autorDAO = new AutorDAO();
                        AutorDAO.SalvarAutor(nome);
                        JOptionPane.showMessageDialog(null,"Autor cadastrada com sucesso");
                        txtNome.setText("");
                    }
                }
        );
        painel.add(lblNome);
        painel.add(txtNome);
        painel.add(new JLabel(""));
        painel.add(btnSalvar);
        add(painel);

    }
}




