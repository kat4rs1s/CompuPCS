/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import javax.swing.SwingUtilities;
import vista.CRUD_Clientes;

/**
 *
 * @author user
 */
public class AppProductos {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CRUD_Clientes().setVisible(true);
        });
    }
}
