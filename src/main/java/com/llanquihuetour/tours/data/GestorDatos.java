package com.llanquihuetour.tours.data;

import com.llanquihuetour.tours.model.Tour;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class GestorDatos {

        public ArrayList<Tour> cargarTours(String archivo) {

            ArrayList<Tour> tours = new ArrayList<>();

            try {

                InputStream inputStream =
                        getClass().getClassLoader().getResourceAsStream(archivo);

                if (inputStream == null) {
                    throw new RuntimeException("No se encontró el archivo tours.txt");
                }

                BufferedReader br = new BufferedReader(
                        new InputStreamReader(inputStream)
                );

                String linea;

                while ((linea = br.readLine()) != null) {

                    String[] datos = linea.split(";");

                    String nombre = datos[0];
                    String tipo = datos[1];
                    double precio = Double.parseDouble(datos[2]);

                    Tour tour = new Tour(nombre, tipo, precio);

                    tours.add(tour);
                }

                br.close();

            } catch (Exception e) {
                System.out.println("Error al leer archivo: " + e.getMessage());
            }

            return tours;
        }
}
