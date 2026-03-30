/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.*;
import java.util.*;

/**
 *
 * @author yessm
 */
public class GestorAlumnos {

    public static List<String> mostrarAlumnos(String c) {
        List<String> lineas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(GestorCursos.abrirCurso(c)))) {
            String l;
            while ((l = br.readLine()) != null) {
                if (!l.isEmpty()) {
                    lineas.add(l);
                }
            }
        } catch (Exception e) {
            System.out.println("error al leerr");
        }
        return lineas;
    }

    public static void añadirAlumno(String c, Alumno a) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(GestorCursos.abrirCurso(c), true))) {
            bw.write(a.toFile());
            bw.newLine();
        } catch (IOException e) {
        }
    }

    public static void eliminarAlumno(String c, String dni) throws IOException {
        // lee todo y lo filtra en una lista
        List<String> temporal = new ArrayList<>();
        for (String s : mostrarAlumnos(c)) {
            if (!s.contains(dni)) {
                temporal.add(s);
            }
        }
        // sobreescribe el archivo
        try (PrintWriter pw = new PrintWriter(new FileWriter(GestorCursos.abrirCurso(c)))) {
            for (String s : temporal) {
                pw.println(s);
            }
        }
    }

    public static Alumno buscarAlumno(String c, String dni) throws FileNotFoundException {
        // busca al alumno por el dni
        for (String l : mostrarAlumnos(c)) {
            if (l.contains(dni)) {
                return Alumno.fromLine(l);
            }
        }
        return null;
    }

    public static boolean alumnoExiste(String c, String d) throws FileNotFoundException {
        return buscarAlumno(c, d) != null;
    }

    public static void editarAlumno(String c, String d, Alumno n) throws IOException {
        // borra el viejo y mete el nuevo
        eliminarAlumno(c, d);
        añadirAlumno(c, n);
    }
}
