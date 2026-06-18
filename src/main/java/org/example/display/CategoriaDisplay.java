package org.example.display;

import org.example.Dao.CategoriaDAO;

import javax.swing.*;
import java.awt.*;

public class CategoriaDisplay extends JFrame {
    public CategoriaDisplay() {
        setTitle("Cadastrar categoria");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel();
        painel.setLayout(new GridLayout(3,2,10,10));

        JLabel lblClassificacao = new JLabel("Classificação");
        JTextField textClassificacao = new JTextField();
        JButton btnSalvar = new JButton("Salvar");
            btnSalvar.addActionListener(e-> {
                String  classificacao = textClassificacao.getText();
                    if (classificacao.isEmpty()) {
                        JOptionPane.showMessageDialog(null,"Digite um valor");
                    }
                    else{
                        CategoriaDAO categoriaDAO = new CategoriaDAO();
                        categoriaDAO.SalvarCategoria(classificacao);
                        JOptionPane.showMessageDialog(null,"Catgoria salva com sucesso");
                        textClassificacao.setText("");
                    }
                //JOptionPane.showMessageDialog(null, "botão clicado ");
            });

        painel.add(lblClassificacao);
        painel.add(textClassificacao);
        painel.add(new JLabel("Salvar"));
        painel.add(btnSalvar);
        add(painel);

    }
}
