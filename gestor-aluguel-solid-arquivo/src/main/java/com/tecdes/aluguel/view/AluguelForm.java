package com.tecdes.aluguel.view;

import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import com.tecdes.aluguel.controller.AluguelController;
import com.tecdes.aluguel.model.Aluguel;
import com.tecdes.aluguel.model.AluguelApartamento;
import com.tecdes.aluguel.model.AluguelCasa;
import com.tecdes.aluguel.model.AluguelComercial;
import com.tecdes.aluguel.model.AluguelTemporada;

public class AluguelForm extends JFrame {

    private JTextField txtValor;
    private JTextField txtMeses;
    private JComboBox<String> cmbTipo;
    private JTextArea txtResultado;
    private AluguelController controller;

    public AluguelForm() {
        controller = new AluguelController();

        setSize(420, 520);
        setTitle("Gestor de Aluguel");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        JLabel lblValor = new JLabel("Valor Mensal (R$):");
        lblValor.setBounds(40, 30, 150, 25);
        add(lblValor);

        txtValor = new JTextField();
        txtValor.setBounds(190, 30, 100, 25);
        add(txtValor);

        JLabel lblMeses = new JLabel("Quantidade de meses:");
        lblMeses.setBounds(40, 70, 150, 25);
        add(lblMeses);

        txtMeses = new JTextField();
        txtMeses.setBounds(190, 70, 100, 25);
        add(txtMeses);

        JLabel lblTipo = new JLabel("Tipo de Aluguel:");
        lblTipo.setBounds(40, 110, 150, 25);
        add(lblTipo);

        cmbTipo = new JComboBox<>(new String[]{"Casa", "Apartamento", "Comercial", "Temporada"});
        cmbTipo.setBounds(190, 110, 150, 25);
        add(cmbTipo);

        JButton btnProcessar = new JButton("Calcular");
        btnProcessar.setBounds(120, 160, 180, 35);
        add(btnProcessar);

        JButton btnRecarregar = new JButton("Recarregar Histórico");
        btnRecarregar.setBounds(120, 200, 180, 35);
        add(btnRecarregar);

        txtResultado = new JTextArea();
        txtResultado.setEditable(false);
        txtResultado.setLineWrap(true);
        txtResultado.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(txtResultado);
        scroll.setBounds(40, 260, 320, 200);
        add(scroll);

        btnProcessar.addActionListener(e -> processar());
        btnRecarregar.addActionListener(e -> { txtResultado.setText(controller.listarAlugueis());
});

    }
private void processar() {
try {
            double valor = Double.parseDouble(txtValor.getText());
            String tipo = (String) cmbTipo.getSelectedItem();

            Aluguel aluguel;

            if (tipo.equals("Temporada")) {
                int dias = Integer.parseInt(txtMeses.getText()); // mesmo campo, mas significa dias
                aluguel = new AluguelTemporada(valor, dias);
            } else {
                int meses = Integer.parseInt(txtMeses.getText());
                if (tipo.equals("Casa")) aluguel = new AluguelCasa(valor, meses);
                else if (tipo.equals("Apartamento")) aluguel = new AluguelApartamento(valor, meses);
                else aluguel = new AluguelComercial(valor, meses);
            }

            controller.processarAluguel(aluguel);
            txtResultado.append(aluguel.calcular() + "\n");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    };



    }

