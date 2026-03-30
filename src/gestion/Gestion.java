/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestion;

import vista.VentanaCursos;

/**
 *
 * @author yessm
 */
public class Gestion {

    public static void main(String[] args) {
        // lanzamos la ventana de los cursos para empezar
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // creamos el objeto de la vista principal
                VentanaCursos vp = new VentanaCursos();
                vp.setLocationRelativeTo(null); // que salga en el centro
                vp.setVisible(true);
            }
        });
    }
}
