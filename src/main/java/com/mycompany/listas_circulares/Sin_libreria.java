package com.mycompany.listas_circulares;

public class Sin_libreria {

    // Clase Nodo: representa un proceso en la lista
    static class Nodo {
        String proceso;
        Nodo sig;
        Nodo ant;

        public Nodo(String proceso) {
            this.proceso = proceso;
        }
    }

    // Clase ListaCircularDoble: maneja la lista circular doblemente enlazada
    static class ListaCircularDoble {
        Nodo cabeza = null;

        // Agregar un nuevo proceso a la lista
        public void agregar(String proceso) {
            Nodo nuevo = new Nodo(proceso);
            if (cabeza == null) {
                cabeza = nuevo;
                cabeza.sig = cabeza;
                cabeza.ant = cabeza;
            } else {
                Nodo ultimo = cabeza.ant;
                ultimo.sig = nuevo;
                nuevo.ant = ultimo;
                nuevo.sig = cabeza;
                cabeza.ant = nuevo;
            }
        }

        // Simular la ejecucion de procesos en ambas direcciones
        public void simular(int vueltas) {
            if (cabeza == null) return;

            Nodo actual = cabeza;

            System.out.println("Simulacion de planificacion circular (adelante y atras):");

            // Recorre hacia adelante
            for (int i = 0; i < vueltas; i++) {
                System.out.println("Procesando -> " + actual.proceso);
                actual = actual.sig;
            }

            System.out.println("\nCambiando direccion...");

            // Recorre hacia atras
            actual = actual.ant; // comenzar desde el último proceso visitado
            for (int i = 0; i < vueltas; i++) {
                System.out.println("Procesando <- " + actual.proceso);
                actual = actual.ant;
            }
        }
    }

    // Programa principal
    public static void main(String[] args) {
        ListaCircularDoble planificador = new ListaCircularDoble();

        planificador.agregar("Proceso A");
        planificador.agregar("Proceso B");
        planificador.agregar("Proceso C");
        planificador.agregar("Proceso D");

        planificador.simular(6);
    }
}
