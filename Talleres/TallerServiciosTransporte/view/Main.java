package view;

import domain.Airplane;
import domain.Boat;
import domain.Bus;
import domain.Taxi;
import domain.Train;
import domain.TransportService;
import java.util.Locale;
import java.util.Scanner;

/**
 * Console view for managing transport services using polymorphism.
 */
public class Main {

    private static final int MAX_SERVICES = 100;

    private static final TransportService[] services = new TransportService[MAX_SERVICES];
    private static int serviceCount = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option = 0;

        do {
            printMenu();
            if (!scanner.hasNextLine()) {
                break;
            }
            option = readInt(scanner, "Seleccione una opción: ");

            switch (option) {
                case 1:
                    createService(scanner);
                    break;
                case 2:
                    showAllServices();
                    break;
                case 3:
                    findAndShowService(scanner);
                    break;
                case 4:
                    showTotalFare();
                    break;
                case 5:
                    System.out.println("Saliendo del programa. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor seleccione entre 1 y 5.");
            }
            System.out.println();
        } while (option != 5);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("===== SERVICIOS DE TRANSPORTE =====");
        System.out.println("1. Crear un servicio de transporte");
        System.out.println("2. Mostrar todos los servicios");
        System.out.println("3. Consultar un servicio por ID");
        System.out.println("4. Mostrar el total de las tarifas");
        System.out.println("5. Salir");
    }

    private static void createService(Scanner scanner) {
        if (serviceCount >= services.length) {
            System.out.println("No se pueden agregar más servicios: el arreglo está lleno (máximo "
                    + MAX_SERVICES + ").");
            return;
        }

        System.out.println("--- Tipo de servicio ---");
        System.out.println("1. Taxi");
        System.out.println("2. Bus");
        System.out.println("3. Train");
        System.out.println("4. Airplane");
        System.out.println("5. Boat");
        int typeOption = readInt(scanner, "Seleccione el tipo de servicio: ");

        if (typeOption < 1 || typeOption > 5) {
            System.out.println("Tipo de servicio no válido.");
            return;
        }

        int id = readInt(scanner, "Ingrese el ID del servicio: ");
        if (findServiceById(id) != null) {
            System.out.println("Error: ya existe un servicio registrado con el ID " + id + ".");
            return;
        }

        try {
            TransportService newService = buildService(scanner, typeOption, id);
            services[serviceCount] = newService;
            serviceCount++;
            System.out.println("Servicio registrado exitosamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error de validación: " + e.getMessage());
        }
    }

    private static TransportService buildService(Scanner scanner, int typeOption, int id) {
        switch (typeOption) {
            case 1: {
                double baseFare = readDouble(scanner, "Ingrese la tarifa base: ");
                double pricePerKm = readDouble(scanner, "Ingrese el precio por kilómetro: ");
                double distanceKm = readDouble(scanner, "Ingrese la distancia (km): ");
                return new Taxi(id, baseFare, pricePerKm, distanceKm);
            }
            case 2: {
                double fixedPrice = readDouble(scanner, "Ingrese el valor fijo por pasajero: ");
                int passengers = readInt(scanner, "Ingrese la cantidad de pasajeros: ");
                return new Bus(id, fixedPrice, passengers);
            }
            case 3: {
                double fixedPrice = readDouble(scanner, "Ingrese el cargo fijo del servicio: ");
                double pricePerKm = readDouble(scanner, "Ingrese el precio por kilómetro: ");
                double distanceKm = readDouble(scanner, "Ingrese la distancia (km): ");
                return new Train(id, fixedPrice, pricePerKm, distanceKm);
            }
            case 4: {
                double baseFare = readDouble(scanner, "Ingrese la tarifa base: ");
                double pricePerKg = readDouble(scanner, "Ingrese el precio por kilogramo: ");
                double luggageWeightKg = readDouble(scanner, "Ingrese el peso del equipaje (kg): ");
                return new Airplane(id, baseFare, pricePerKg, luggageWeightKg);
            }
            case 5: {
                double baseFare = readDouble(scanner, "Ingrese la tarifa base: ");
                double pricePerKm = readDouble(scanner, "Ingrese el precio por kilómetro: ");
                double distanceKm = readDouble(scanner, "Ingrese la distancia (km): ");
                double fixedPrice = readDouble(scanner, "Ingrese el cargo fijo de embarque: ");
                return new Boat(id, baseFare, pricePerKm, distanceKm, fixedPrice);
            }
            default:
                throw new IllegalArgumentException("Tipo de servicio no válido.");
        }
    }

    private static void showAllServices() {
        if (serviceCount == 0) {
            System.out.println("No hay servicios registrados.");
            return;
        }

        System.out.println("--- Lista de servicios ---");
        for (int i = 0; i < serviceCount; i++) {
            printService(services[i]);
        }
    }

    private static void findAndShowService(Scanner scanner) {
        if (serviceCount == 0) {
            System.out.println("No hay servicios registrados.");
            return;
        }

        int id = readInt(scanner, "Ingrese el ID del servicio a consultar: ");
        TransportService service = findServiceById(id);
        if (service == null) {
            System.out.println("No existe ningún servicio con el ID " + id + ".");
            return;
        }

        printService(service);
    }

    private static void showTotalFare() {
        if (serviceCount == 0) {
            System.out.println("No hay servicios registrados.");
            return;
        }

        double total = 0;
        for (int i = 0; i < serviceCount; i++) {
            total += services[i].calculateFare();
        }
        System.out.printf(Locale.US, "Total de tarifas: $%.2f%n", total);
    }

    private static TransportService findServiceById(int id) {
        for (int i = 0; i < serviceCount; i++) {
            if (services[i].getId() == id) {
                return services[i];
            }
        }
        return null;
    }

    private static void printService(TransportService service) {
        System.out.printf(
                Locale.US,
                "ID: %d | Tipo: %s | Información: %s | Tarifa: $%.2f%n",
                service.getId(),
                service.getClass().getSimpleName(),
                service.toString(),
                service.calculateFare()
        );
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return -1;
            }
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor ingrese un número entero.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return -1;
            }
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor ingrese un número válido.");
            }
        }
    }
}

