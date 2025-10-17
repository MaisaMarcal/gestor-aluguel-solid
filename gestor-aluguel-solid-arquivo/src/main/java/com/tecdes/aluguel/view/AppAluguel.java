package com.tecdes.aluguel.view;


import javax.swing.SwingUtilities;

public class AppAluguel {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AluguelForm().setVisible(true));
    }
}
