package util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class GeneradorCSV {
    public static void main(String[] args) {
        String ruta = "clientes.csv";
        String[] nombres = {"Carlos Perez", "Ana Gomez", "Luis Torres", "Maria Lopez", "Jorge Mendoza", "Sofia Ruiz", "Diego Castro", "Elena Ortiz"};
        String[] ciudades = {"Quito", "Guayaquil", "Cuenca", "Ambato", "Loja", "Manta"};
        Random rand = new Random();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, StandardCharsets.UTF_8))) {
            bw.write("id,nombre,email,ciudad,edad\n");

            int idActual = 1;
            for (int i = 1; i <= 1050; i++) {
                // Cada 21 filas inyectamos un error intencional (50 errores en total)
                if (i % 21 == 0) {
                    int tipoError = (i / 21) % 7;
                    switch (tipoError) {
                        case 0 -> bw.write(idActual + ",Pedro SinEdad,pedro@mail.com,Quito,veinticinco\n"); // Edad texto
                        case 1 -> bw.write(idActual + ",Laura Incompleta,laura@mail.com,Cuenca\n");       // Faltan columnas
                        case 2 -> bw.write(idActual + ",Mario Extra,mario@mail.com,Loja,30,ColumnaExtra\n"); // Sobra columna
                        case 3 -> bw.write(idActual + ",Lucia CorreoMal,luciamail.com,Guayaquil,28\n");     // Email sin @
                        case 4 -> bw.write(idActual + ",,vacio@mail.com,Ambato,35\n");                      // Nombre vacío
                        case 5 -> bw.write("1,ID Duplicado,dup@mail.com,Manta,40\n");                       // ID duplicado
                        case 6 -> bw.write(idActual + ",Edad Negativa,neg@mail.com,Quito,-5\n");            // Edad negativa
                    }
                    idActual++;
                } else {
                    String nombre = nombres[rand.nextInt(nombres.length)] + " " + idActual;
                    String email = "cliente" + idActual + "@ejemplo.com";
                    String ciudad = ciudades[rand.nextInt(ciudades.length)];
                    int edad = 18 + rand.nextInt(63); // 18 a 80 años
                    bw.write(idActual + "," + nombre + "," + email + "," + ciudad + "," + edad + "\n");
                    idActual++;
                }
            }
            System.out.println("Archivo 'clientes.csv' generado exitosamente con 1,050 registros (1,000 válidos y 50 con errores).");
        } catch (IOException e) {
            System.err.println("Error generando CSV: " + e.getMessage());
        }
    }
}