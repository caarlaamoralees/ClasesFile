
import java.io.File;
import java.io.IOException;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author carlamorales
 */
public class Ejercicio1 {

    public static void main(String[] args) {
        String carpeta = "Carla_Morales_1";   // nombre de la carpeta
        String fichero = "Carla_Morales.txt"; // nombre del fichero

        File dir = new File(carpeta);
        if (!dir.exists()) { // si la carpeta no existe la crea
            dir.mkdir();
            System.out.println("Carpeta creada: " + dir.getAbsolutePath());
        }

        File file = new File(dir, fichero);
        try {
            //crea el fichero y devuelve true si no existia
            if (file.createNewFile()) {
                System.out.println("Fichero creado: " + file.getAbsolutePath());
            } else {
                System.out.println("El fichero ya existe");
            }
        } catch (IOException e) {
            e.printStackTrace(); //captura cualquier error al crear el fichero
        }
    }
}
    
