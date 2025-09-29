
import java.io.File;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author carlamorales
 */

public class Ejercicio3 {
    public static void main(String[] args) {
        File dir = new File("/Users/carlamorales/Downloads/CEU/Desarrollo de interfaces"); // para el directorio actual
        listarContenido(dir, "");
    }

    // listar los ficheros y si encuentra una carpeta vuelve a llamarse a si mismo
    public static void listarContenido(File dir, String indentacion) {
        File[] archivos = dir.listFiles(); // devuelve los elementos de la carpeta
        if (archivos != null) {
            for (File f : archivos) {
                if (f.isDirectory()) {
                    System.out.println(indentacion + "[DIR] " + f.getName());
                    listarContenido(f, indentacion + "   "); // recorre la subcarpeta 
                } else {
                    System.out.println(indentacion + "[FILE] " + f.getName());
                }
            }
        }
    }
}
