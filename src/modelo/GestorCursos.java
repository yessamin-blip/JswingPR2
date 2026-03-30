/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author yessm
 */
public class GestorCursos {

    // carpeta principal de los datos
    private static final String PATH = "datos/";

    public static void crearCurso(String name) {
        File folder = new File(PATH + name.toLowerCase());
        if (!folder.exists()) {
            folder.mkdirs();
            try {
                // crea el archivo de texto vacio
                new File(folder, "alumnos.txt").createNewFile();
            } catch (IOException e) {
                System.out.println("No se pudo creear el archivo");
            }
        }
    }

    public static List<String> listarCurso() {
        List<String> lista = new ArrayList<>();
        File root = new File(PATH);
        if (root.exists()) {
            for (File f : root.listFiles()) {
                if (f.isDirectory()) {
                    lista.add(f.getName());
                }
            }
        }
        return lista;
    }

    public static String abrirCurso(String c) {
        return PATH + c.toLowerCase() + "/alumnos.txt";
    }

    public static int totalAlumnos() {
        int suma = 0;
        for (String c : listarCurso()) {
            try (Scanner s = new Scanner(new File(abrirCurso(c)))) {
                while (s.hasNextLine()) {
                    s.nextLine();
                    suma++;
                }
            } catch (Exception e) {
            }
        }
        return suma;
    }

    public static boolean cursoExiste(String c) {
        return new File(PATH + c.toLowerCase()).exists();
    }

    // este sirve para borrar la carpeta y lo de dentro
    public static void eliminarCurso(String nombre_curso) {
        File carpeta = new File(PATH + nombre_curso.toLowerCase());
        if (carpeta.exists()) {
            // primero borramos el txt que hay dentro
            File archivo = new File(carpeta, "alumnos.txt");
            archivo.delete();
            // ahora ya deja borrar la carpeta
            carpeta.delete();
        }
    }
}
