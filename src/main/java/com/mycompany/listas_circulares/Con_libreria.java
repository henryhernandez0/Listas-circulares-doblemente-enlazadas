package com.mycompany.listas_circulares;

import java.util.LinkedList;

public class Con_libreria {

    public static void main(String[] args) {
        // Crear lista enlazada con los procesos
        LinkedList<String> procesos = new LinkedList<>();
        procesos.add("Proceso A");
        procesos.add("Proceso B");
        procesos.add("Proceso C");
        procesos.add("Proceso D");

        System.out.println("Simulacion con LinkedList (Round-Robin circular):");

        int vueltas = 6; // Cantidad de pasos de la simulacion
        int indice = 0;

        // Recorrido hacia adelante (simulacion circular)
        for (int i = 0; i < vueltas; i++) {
            System.out.println("Procesando -> " + procesos.get(indice));
            indice = (indice + 1) % procesos.size(); // avanzar circularmente
        }

        System.out.println("\nCambiando direccion...");

        // Ajustar el indice para recorrer en sentido contrario
        indice = (indice - 1 + procesos.size()) % procesos.size();

        // Recorrido hacia atras (simulacion circular inversa)
        for (int i = 0; i < vueltas; i++) {
            System.out.println("Procesando <- " + procesos.get(indice));
            indice = (indice - 1 + procesos.size()) % procesos.size();
        }
    }
}