import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/*
 Aplicación principal (interfaz consola)
 Autor: Andres Felipe Corredor Huertas
*/
public class AppStayNow {
    private static ControladorStayNow controlador = new ControladorStayNow();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Bienvenido a StayNow");
        boolean running = true;
        while (running) {
            mostrarMenu();
            String opcion = scanner.nextLine();
            switch (opcion) {
                case "1":
                    opcionRegistrarCliente();
                    break;
                case "2":
                    opcionRegistrarAlojamiento();
                    break;
                case "3":
                    opcionCrearReserva();
                    break;
                case "4":
                    controlador.mostrarReservas();
                    break;
                case "5":
                    opcionRegistrarPago();
                    break;
                case "6":
                    opcionExportarCSV();
                    break;
                case "7":
                    running = false;
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }
        System.out.println("Saliendo...");
    }

    private static void mostrarMenu() {
        System.out.println("\nSeleccione una opción:");
        System.out.println("1. Registrar cliente");
        System.out.println("2. Registrar alojamiento");
        System.out.println("3. Crear reserva");
        System.out.println("4. Mostrar reservas");
        System.out.println("5. Registrar pago");
        System.out.println("6. Exportar datos CSV");
        System.out.println("7. Salir");
        System.out.print("Opción: ");
    }

    private static void opcionRegistrarCliente() {
        System.out.print("ID: ");
        String id = scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        Cliente c = new Cliente(id, nombre, email);
        controlador.registrarCliente(c);
        System.out.println("Cliente registrado.");
    }

    private static void opcionRegistrarAlojamiento() {
        System.out.print("Código: ");
        String codigo = scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Ubicación: ");
        String ubicacion = scanner.nextLine();
        System.out.print("Precio por noche (COP): ");
        double precio = Double.parseDouble(scanner.nextLine());
        System.out.print("Tipo (Hotel/Apartamento/Cabana): ");
        String tipo = scanner.nextLine();
        if ("Hotel".equalsIgnoreCase(tipo)) {
            System.out.print("Estrellas: ");
            int estrellas = Integer.parseInt(scanner.nextLine());
            System.out.print("Servicio desayuno (true/false): ");
            boolean desayuno = Boolean.parseBoolean(scanner.nextLine());
            controlador.registrarAlojamiento(new Hotel(codigo, nombre, ubicacion, precio, estrellas, desayuno));
        } else if ("Apartamento".equalsIgnoreCase(tipo)) {
            System.out.print("Número de habitaciones: ");
            int numHab = Integer.parseInt(scanner.nextLine());
            System.out.print("Tiene parqueadero (true/false): ");
            boolean parque = Boolean.parseBoolean(scanner.nextLine());
            controlador.registrarAlojamiento(new Apartamento(codigo, nombre, ubicacion, precio, numHab, parque));
        } else if ("Cabana".equalsIgnoreCase(tipo)) {
            System.out.print("Zona: ");
            String zona = scanner.nextLine();
            System.out.print("Capacidad personas: ");
            int cap = Integer.parseInt(scanner.nextLine());
            controlador.registrarAlojamiento(new Cabana(codigo, nombre, ubicacion, precio, zona, cap));
        } else {
            System.out.println("Tipo no reconocido, registro cancelado.");
            return;
        }
        System.out.println("Alojamiento registrado.");
    }

    private static void opcionCrearReserva() {
        try {
            System.out.print("ID cliente: ");
            String idCliente = scanner.nextLine();
            System.out.print("Código alojamiento: ");
            String codigo = scanner.nextLine();
            System.out.print("Fecha entrada (YYYY-MM-DD): ");
            LocalDate entrada = LocalDate.parse(scanner.nextLine());
            System.out.print("Fecha salida (YYYY-MM-DD): ");
            LocalDate salida = LocalDate.parse(scanner.nextLine());
            Reserva r = controlador.crearReserva(idCliente, codigo, entrada, salida);
            System.out.println("Reserva creada. Total (COP): " + r.getTotalReserva());
        } catch (ClienteNoEncontradoException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (FechaInvalidaException e) {
            System.out.println("Error de fechas: " + e.getMessage());
        } catch (DateTimeParseException | IllegalArgumentException e) {
            System.out.println("Entrada inválida: " + e.getMessage());
        }
    }

    private static void opcionRegistrarPago() {
        System.out.print("ID pago: ");
        String idPago = scanner.nextLine();
        System.out.print("Monto (COP): ");
        double monto = Double.parseDouble(scanner.nextLine());
        System.out.print("Método pago: ");
        String metodo = scanner.nextLine();
        Pago p = new Pago(idPago, monto, metodo);
        p.registrarPago();
        controlador.registrarPago(p);
    }

    private static void opcionExportarCSV() {
        System.out.print("Carpeta destino (ej: data): ");
        String carpeta = scanner.nextLine();
        try {
            controlador.guardarDatosCSV(carpeta);
            System.out.println("Datos guardados en " + carpeta);
        } catch (ArchivoNoEncontradoException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }
}
