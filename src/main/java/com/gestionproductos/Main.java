package main.java.com.gestionproductos;

import main.java.com.gestionproductos.vista.GestionProductos;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Error al configurar el Look and Feel: " + e.getMessage());
        }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                GestionProductos ventana = new GestionProductos();
                ventana.setVisible(true);
            }
        });
    }
}