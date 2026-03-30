/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author yessm
 */
public class Alumno {

    // variabls del estudiante
    private String nombre_user;
    private String apellido_user;
    private int age;
    private String dni_pila;

    public Alumno(String n, String a, int e, String d) {
        this.nombre_user = n;
        this.apellido_user = a;
        this.age = e;
        this.dni_pila = d;
    }

    public String getNombre() {
        return nombre_user;
    }

    public String getApellido() {
        return apellido_user;
    }

    public int getEdad() {
        return age;
    }

    public String getDNI() {
        return dni_pila;
    }

    // guarda en el text con punto y coma 
    public String toFile() {
        return nombre_user + ";" + apellido_user + ";" + age + ";" + dni_pila;
    }

    public static Alumno fromLine(String linea) {
        // corregido el split a punto y coma
        String[] data = linea.split(";");
        return new Alumno(data[0].trim(), data[1].trim(), Integer.parseInt(data[2].trim()), data[3].trim());
    }

    @Override
    public String toString() {
        return "Alumno: " + nombre_user + " " + apellido_user + " (" + dni_pila + ")";
    }
}
