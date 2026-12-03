package br.com.eldoria;

import br.com.eldoria.view.JanelaPrincipal;

import javax.swing.SwingUtilities;

public class Main {
    private Main() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new JanelaPrincipal().setVisible(true));
    }
}
