/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.GestorAlumnos;
import modelo.Alumno;

/**
 *
 * @author yessm
 */
public class ControladorAlumnos {

    // saca la lista del fichero de texto
    public static List<String> obtener_datos(String curso_nombre) {
        return GestorAlumnos.mostrarAlumnos(curso_nombre);
    }

    public static void guardar_nuevo(String c, Alumno est) throws FileNotFoundException {
        if (GestorAlumnos.alumnoExiste(c, est.getDNI())) {
            JOptionPane.showMessageDialog(null, "El alumno ya se encuentra registrado",
                    "AVISO", JOptionPane.WARNING_MESSAGE);
        } else {
            GestorAlumnos.añadirAlumno(c, est);
        }
    }

    public static void borrar_alumno(String cur, String identificador) throws IOException {
        if (!GestorAlumnos.alumnoExiste(cur, identificador)) {
            JOptionPane.showMessageDialog(null, "No existe el DNI introducido",
                    "ERROR", JOptionPane.ERROR_MESSAGE);
        } else {
            GestorAlumnos.eliminarAlumno(cur, identificador);
        }
    }

    public static Alumno buscar_por_id(String c, String d) throws FileNotFoundException {
        return GestorAlumnos.buscarAlumno(c, d);
    }

    public static void actualizar_datos(String c, String d, Alumno modificado) throws IOException {
        if (GestorAlumnos.alumnoExiste(c, d)) {
            GestorAlumnos.editarAlumno(c, d, modificado);
        } else {

            JOptionPane.showMessageDialog(null, "Alumno no se ha podido encontrar para editar",
                    "Error fatal", JOptionPane.ERROR_MESSAGE);
        }
    }
}
