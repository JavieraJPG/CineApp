package model;

import java.util.ArrayList;
import java.util.List;

public class Funcion {

    private Pelicula pelicula;
    private String horario;
    private int capacidad;
    private List<Entrada> entradasVendidas;

    public Funcion(Pelicula pelicula, String horario, int capacidad) {
        this.pelicula = pelicula;
        this.horario = horario;
        this.capacidad = capacidad;
        this.entradasVendidas = new ArrayList<>();
    }

    public Pelicula getPelicula() {
        return pelicula;
    }

    public String getHorario() {
        return horario;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public List<Entrada> getEntradasVendidas() {
        return entradasVendidas;
    }

    public int getAsientosDisponibles() {
        return capacidad - entradasVendidas.size();
    }

    public boolean asientoOcupado(int numeroAsiento) {
        for (Entrada entrada : entradasVendidas) {
            if (entrada.getNumeroAsiento() == numeroAsiento) {
                return true;
            }
        }
        return false;
    }

    public boolean venderEntrada(Entrada entrada) {
        if (getAsientosDisponibles() <= 0) {
            System.out.println("No hay asientos disponibles.");
            return false;
        }

        if (asientoOcupado(entrada.getNumeroAsiento())) {
            System.out.println("El asiento ya está ocupado.");
            return false;
        }

        entradasVendidas.add(entrada);
        return true;
    }

    public void mostrarInfo() {
        System.out.println("Película: " + pelicula.getTitulo());
        System.out.println("Horario: " + horario);
        System.out.println("Capacidad: " + capacidad);
        System.out.println("Asientos disponibles: " + getAsientosDisponibles());
    }
}