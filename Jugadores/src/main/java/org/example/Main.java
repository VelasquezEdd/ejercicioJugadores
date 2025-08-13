package org.example;

import org.example.modelos.Jugadores;

import java.util.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Jugadores> listaJugadores = new ArrayList<>();
        Map<Integer, Jugadores> mapaCamisetas = new HashMap<>();
        Integer opcion = null;
        Integer id = 0;

        while (true) {
            System.out.print("""
                             \n1. Registrar jugador
                             2. Mostrar todos
                             3. Buscar por camiseta
                             4. Salir
                             Opción: """);
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    id ++;
                    System.out.print("Nombre: "); String nombre = sc.nextLine();
                    System.out.print("Número de camiseta: "); int numCam = sc.nextInt(); sc.nextLine();
                    System.out.print("Posición: "); String posicion = sc.nextLine();
                    System.out.print("Equipos (separados por comas): "); List<String> equipos = Arrays.asList(sc.nextLine().split(","));
                    System.out.print("Número de lesiones: "); int lesiones = sc.nextInt();

                    Jugadores j = new Jugadores(id,numCam, lesiones,nombre, posicion, equipos);
                    listaJugadores.add(j);
                    mapaCamisetas.put(numCam, j);
                    System.out.println("✅ Jugador registrado con ID: " + j.getId());
                }
                case 2 -> {
                    if (listaJugadores.isEmpty()) System.out.println("No hay jugadores.");
                    else {
                        for (int i = 0; i <listaJugadores.size(); i++) {
                            System.out.println("id: "+listaJugadores.get(i).getId());
                            System.out.println("Nombre: "+listaJugadores.get(i).getNombre());
                            System.out.println("Número de camiseta: "+listaJugadores.get(i).getNumCamiseta());
                            System.out.println("Posición: "+listaJugadores.get(i).getPosicion());
                            System.out.println("Número de lesiones: "+listaJugadores.get(i).getNumLesiones());
                            System.out.println("fecha de registro: "+listaJugadores.get(i).getFechaRegistro());
                            System.out.println("Equipos: ");
                            for (int j = 0; j <listaJugadores.get(i).getEquipos().size(); j++) {
                                System.out.println("-> "+listaJugadores.get(i).getEquipos().get(j));
                            }
                            System.out.println();
                        }
                    }
                }
                case 3 -> {
                    System.out.print("Número de camiseta a buscar: ");
                    int numCam = sc.nextInt();

                    Jugadores jugador = mapaCamisetas.get(numCam);

                    if (jugador != null) {
                        System.out.println("id: " + jugador.getId());
                        System.out.println("Nombre: " + jugador.getNombre());
                        System.out.println("Número de camiseta: " + jugador.getNumCamiseta());
                        System.out.println("Posición: " + jugador.getPosicion());
                        System.out.println("Número de lesiones: " + jugador.getNumLesiones());
                        System.out.println("Fecha de registro: " + jugador.getFechaRegistro());
                        System.out.println("Equipos: ");
                        for (String equipo : jugador.getEquipos()) {
                            System.out.println("-> " + equipo);
                        }
                    } else {
                        System.out.println("Jugador no encontrado.");
                    }
                }
                case 4 -> { System.out.println("Saliendo..."); sc.close(); return; }
                default -> System.out.println("Opción inválida.");
            }
        }


    }
}