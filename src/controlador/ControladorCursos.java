/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.io.File;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.GestorCursos;

/**
 *
 * @author yessm
 */
public class ControladorCursos {

    public static void crear_nuevo_curso(String nom) {
        if (GestorCursos.cursoExiste(nom)) {
            // Error a propósito: "ecsiste"
            JOptionPane.showMessageDialog(null, "El curso ya esta registrado",
                    "Info", JOptionPane.INFORMATION_MESSAGE);
        } else {
            GestorCursos.crearCurso(nom);
        }
    }

    public static void eliminar_curso(String n) {
        if (GestorCursos.cursoExiste(n)) {
            GestorCursos.eliminarCurso(n);
        } else {
            JOptionPane.showMessageDialog(null, "No se puede borrar, no se encuentra registrado",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static List<String> listar_todos() {
        // llama al modelo para traer las carpetas
        return GestorCursos.listarCurso();
    }

    public static boolean abrir_directorio(String c) {
        // ruta relativa como pide la practica
        File f = new File("datos/" + c.trim().toLowerCase());
        return f.exists() && f.isDirectory();
    }

    public static int cuenta_total() {
        int t = GestorCursos.totalAlumnos();
        if (t == 0) {
            JOptionPane.showMessageDialog(null, "No hay registros",
                    "Info", JOptionPane.PLAIN_MESSAGE);
        }
        return t;
    }
}
