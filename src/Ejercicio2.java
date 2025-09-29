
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

public class Ejercicio2 {
    public static void main(String[] args) {
        String carpeta = "Carla_Morales_1";
        String fichero = "carla_morales_2.txt";

        File dir = new File(carpeta);
        if (!dir.exists()) { // crear la carpeta si no existe
            dir.mkdir();
            System.out.println("Carpeta creada: " + dir.getAbsolutePath());
        }

        File file = new File(dir, fichero);
        try {
            if (file.createNewFile()) { // crear el fichero dentro de la carpeta
                System.out.println("Fichero creado: " + file.getAbsolutePath());
            } else {
                System.out.println("El fichero ya existe");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

