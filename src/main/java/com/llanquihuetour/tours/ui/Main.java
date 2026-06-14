package com.llanquihuetour.tours.ui;

import com.llanquihuetour.tours.data.GestorDatos;
import com.llanquihuetour.tours.model.Tour;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        GestorDatos gestor = new GestorDatos();

        ArrayList<Tour> tours = gestor.cargarTours("tours.txt");

        System.out.println("\nTodos los tours");

        for (Tour tour : tours) { System.out.println(tour); }

        System.out.println("\nTours filtrados por precio mayor a $4000");

        for (Tour tour : tours) {
            if (tour.getPrecio() > 4000) {
                System.out.println(tour);
            }
        }

        System.out.println("\nTours filtrados por comuna Clabuco");
        for (Tour tour : tours) {
            if (tour.getTipo().equalsIgnoreCase("Calbuco")) {
                System.out.println(tour);
            }
        }
    }
}
