package com.heineken.campanas;

import com.heineken.campanas.dao.CampanaDAO;
import com.heineken.campanas.modelo.Campana;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class App {

    private static final Scanner scanner = new Scanner(System.in);
    private static final CampanaDAO campanaDAO = new CampanaDAO();

    public static void main(String[] args) {

        int opcion = 0;

        do {

            System.out.println("\n==================================");
            System.out.println(" SISTEMA DE GESTION DE CAMPANAS");
            System.out.println("            HEINEKEN");
            System.out.println("==================================");

            System.out.println("1. Registrar campaña");
            System.out.println("2. Consultar campañas");
            System.out.println("3. Actualizar campaña");
            System.out.println("4. Eliminar campaña");
            System.out.println("5. Salir");

            System.out.print("\nSeleccione una opcion: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {

                    case 1:
                        registrarCampana();
                        break;

                    case 2:
                        campanaDAO.consultar();
                        break;

                    case 3:
                        actualizarCampana();
                        break;

                    case 4:
                        eliminarCampana();
                        break;

                    case 5:
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opcion no valida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero valido.");
            }

        } while (opcion != 5);

        scanner.close();
    }

    private static void registrarCampana() {

        try {

            System.out.println("\n--- REGISTRAR CAMPAÑA ---");

            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Marca: ");
            String marca = scanner.nextLine();

            System.out.print("Fecha de inicio (AAAA-MM-DD): ");
            LocalDate fechaInicio = LocalDate.parse(scanner.nextLine());

            System.out.print("Fecha de fin (AAAA-MM-DD): ");
            LocalDate fechaFin = LocalDate.parse(scanner.nextLine());

            System.out.print("Presupuesto: ");
            BigDecimal presupuesto = new BigDecimal(scanner.nextLine());

            System.out.print("Estado: ");
            String estado = scanner.nextLine();

            Campana campana = new Campana(
                0,
                nombre,
                marca,
                fechaInicio,
                fechaFin,
                presupuesto,
                estado
            );

            campanaDAO.insertar(campana);

        } catch (DateTimeParseException e) {
            System.out.println("Formato de fecha incorrecto.");
        } catch (NumberFormatException e) {
            System.out.println("El presupuesto debe ser numerico.");
        }
    }

    private static void actualizarCampana() {

        try {

            System.out.println("\n--- ACTUALIZAR CAMPAÑA ---");

            System.out.print("ID de la campaña: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Nuevo estado: ");
            String nuevoEstado = scanner.nextLine();

            campanaDAO.actualizar(id, nuevoEstado);

        } catch (NumberFormatException e) {
            System.out.println("Debe ingresar un ID valido.");
        }
    }

    private static void eliminarCampana() {

        try {

            System.out.println("\n--- ELIMINAR CAMPAÑA ---");

            System.out.print("ID de la campaña: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("¿Esta seguro de eliminar? (S/N): ");
            String confirmacion = scanner.nextLine();

            if (confirmacion.equalsIgnoreCase("S")) {
                campanaDAO.eliminar(id);
            } else {
                System.out.println("Eliminacion cancelada.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Debe ingresar un ID valido.");
        }
    }
}