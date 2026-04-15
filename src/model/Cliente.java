package model;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Persona {

    private List<Entrada> entradas;

    public Cliente(String nombre) {
        super(nombre);
        this.entradas = new ArrayList<>();
    }

    public void agregarEntrada(Entrada entrada) {
        entradas.add(entrada);
    }

    public List<Entrada> getEntradas() {
        return entradas;
    }

    public void mostrarEntradas() {
        if (entradas.isEmpty()) {
            System.out.println("No tiene entradas compradas.");
        } else {
            for (Entrada entrada : entradas) {
                System.out.println(entrada);
            }
        }
    }
}