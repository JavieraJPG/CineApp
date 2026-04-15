package service;

import model.Cliente;
import model.Entrada;
import model.Funcion;
import model.Pelicula;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CineService {

    private List<Cliente> clientes;
    private List<Funcion> funciones;
    private Scanner scanner;

    public CineService() {
        clientes = new ArrayList<>();
        funciones = new ArrayList<>();
        scanner = new Scanner(System.in);
        cargarFuncionesIniciales();
    }

    public void iniciar() {
        int opcion = -1;

        while (opcion != 0) {
            mostrarMenu();

            try {
                System.out.print("Seleccione una opción: ");
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        crearCliente();
                        break;
                    case 2:
                        verCartelera();
                        break;
                    case 3:
                        comprarEntrada();
                        break;
                    case 4:
                        verEntradasDeCliente();
                        break;
                    case 0:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opción inválida.");
                }

            } catch (Exception e) {
                System.out.println("Entrada inválida. Intente nuevamente.");
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("\n===== CINE APP =====");
        System.out.println("1) Crear cliente");
        System.out.println("2) Ver cartelera");
        System.out.println("3) Comprar entrada");
        System.out.println("4) Ver entradas del cliente");
        System.out.println("0) Salir");
    }

    private void cargarFuncionesIniciales() {
        Pelicula pelicula1 = new Pelicula("Avengers", 180);
        Pelicula pelicula2 = new Pelicula("Interstellar", 169);
        Pelicula pelicula3 = new Pelicula("Mario Bros", 92);

        funciones.add(new Funcion(pelicula1, "18:00", 5));
        funciones.add(new Funcion(pelicula2, "20:30", 4));
        funciones.add(new Funcion(pelicula3, "16:00", 6));
    }


    private void crearCliente() {
        System.out.print("Ingrese nombre del cliente: ");
        String nombre = scanner.nextLine();

        if (nombre.isBlank()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }

        Cliente cliente = new Cliente(nombre);
        clientes.add(cliente);
        System.out.println("Cliente creado correctamente.");
    }

    private void verCartelera() {
        if (funciones.isEmpty()) {
            System.out.println("No hay funciones disponibles.");
            return;
        }

        System.out.println("\n===== CARTELERA =====");
        for (int i = 0; i < funciones.size(); i++) {
            System.out.println((i + 1) + ". ");
            funciones.get(i).mostrarInfo();
            System.out.println("---------------------");
        }
    }

    private void comprarEntrada() {
        if (clientes.isEmpty()) {
            System.out.println("Primero debe crear al menos un cliente.");
            return;
        }

        if (funciones.isEmpty()) {
            System.out.println("No hay funciones disponibles.");
            return;
        }

        System.out.println("\n===== CLIENTES =====");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println((i + 1) + ". " + clientes.get(i).getNombre());
        }

        try {
            System.out.print("Seleccione cliente: ");
            int indiceCliente = Integer.parseInt(scanner.nextLine()) - 1;

            if (indiceCliente < 0 || indiceCliente >= clientes.size()) {
                System.out.println("Cliente inválido.");
                return;
            }

            Cliente cliente = clientes.get(indiceCliente);

            System.out.println("\n===== FUNCIONES =====");
            for (int i = 0; i < funciones.size(); i++) {
                System.out.println((i + 1) + ". "
                        + funciones.get(i).getPelicula().getTitulo()
                        + " - " + funciones.get(i).getHorario()
                        + " - Disponibles: " + funciones.get(i).getAsientosDisponibles());
            }

            System.out.print("Seleccione función: ");
            int indiceFuncion = Integer.parseInt(scanner.nextLine()) - 1;

            if (indiceFuncion < 0 || indiceFuncion >= funciones.size()) {
                System.out.println("Función inválida.");
                return;
            }

            Funcion funcion = funciones.get(indiceFuncion);

            if (funcion.getAsientosDisponibles() <= 0) {
                System.out.println("No hay asientos disponibles.");
                return;
            }

            System.out.print("Ingrese número de asiento: ");
            int numeroAsiento = Integer.parseInt(scanner.nextLine());

            if (numeroAsiento <= 0 || numeroAsiento > funcion.getCapacidad()) {
                System.out.println("Número de asiento inválido.");
                return;
            }

            if (funcion.asientoOcupado(numeroAsiento)) {
                System.out.println("Ese asiento ya fue vendido.");
                return;
            }

            Entrada entrada = new Entrada(cliente, funcion, numeroAsiento);

            if (funcion.venderEntrada(entrada)) {
                cliente.agregarEntrada(entrada);
                System.out.println("Entrada comprada correctamente.");
                entrada.mostrarResumen();
            }

        } catch (Exception e) {
            System.out.println("Error al comprar entrada. Revise los datos ingresados.");
        }
    }

    private void verEntradasDeCliente() {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }

        System.out.println("\n===== CLIENTES =====");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println((i + 1) + ". " + clientes.get(i).getNombre());
        }

        try {
            System.out.print("Seleccione cliente: ");
            int indiceCliente = Integer.parseInt(scanner.nextLine()) - 1;

            if (indiceCliente < 0 || indiceCliente >= clientes.size()) {
                System.out.println("Cliente inválido.");
                return;
            }

            Cliente cliente = clientes.get(indiceCliente);

            System.out.println("\n===== ENTRADAS DE " + cliente.getNombre().toUpperCase() + " =====");
            cliente.mostrarEntradas();

        } catch (Exception e) {
            System.out.println("Entrada inválida.");
        }
    }
}