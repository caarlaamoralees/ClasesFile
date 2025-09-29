
import java.io.*;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author carlamorales
 */
public class Ej3Extendido {
    public static void main(String[] args) {
        File dir = new File("/Users/carlamorales/Downloads/CEU/Desarrollo de interfaces"); // carpeta de galeria de stock
        File salida = new File("resultado_listado.txt");

        // PrintWriter simplifica la escritura en los archivos
        try (PrintWriter pw = new PrintWriter(new FileWriter(salida))) {
            listarContenido(dir, "", pw);
            System.out.println("Resultado guardado en: " + salida.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // escribe en el archivo para guardar el contenido de la carpeta en eñ txt
    public static void listarContenido(File dir, String indentacion, PrintWriter pw) {
        File[] archivos = dir.listFiles();
        if (archivos != null) {
            for (File f : archivos) {
                if (f.isDirectory()) {
                    pw.println(indentacion + "[DIR] " + f.getName());
                    listarContenido(f, indentacion + "   ", pw); // de forma recursiva sobre la subcarpeta
                } else {
                    pw.println(indentacion + "[FILE] " + f.getName());
                }
            }
        }
    }
   
}
