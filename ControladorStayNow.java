import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

/*
 Controlador principal del sistema StayNow
 Autor: Andres Felipe Corredor Huertas
*/
public class ControladorStayNow {
    private List<Cliente> clientes = new ArrayList<>();
    private List<Alojamiento> alojamientos = new ArrayList<>();
    private List<Reserva> reservas = new ArrayList<>();
    private List<Pago> pagos = new ArrayList<>();

    // Registro de clientes
    public void registrarCliente(Cliente c) {
        clientes.add(c);
    }

    // Registro de alojamientos
    public void registrarAlojamiento(Alojamiento a) {
        alojamientos.add(a);
    }

    public Cliente buscarClientePorId(String id) {
        for (Cliente c : clientes) {
            if (c.getId().equals(id)) return c;
        }
        return null;
    }

    public Alojamiento buscarAlojamientoPorCodigo(String codigo) {
        for (Alojamiento a : alojamientos) {
            if (a.getCodigo().equals(codigo)) return a;
        }
        return null;
    }

    public Reserva crearReserva(String idCliente, String codigoAlojamiento, LocalDate entrada, LocalDate salida) throws ClienteNoEncontradoException, FechaInvalidaException {
        Cliente c = buscarClientePorId(idCliente);
        if (c == null) throw new ClienteNoEncontradoException("Cliente con id " + idCliente + " no encontrado.");
        Alojamiento a = buscarAlojamientoPorCodigo(codigoAlojamiento);
        if (a == null) {
            throw new IllegalArgumentException("Alojamiento con código " + codigoAlojamiento + " no encontrado.");
        }
        Reserva r = new Reserva(c, a, entrada, salida);
        reservas.add(r);
        return r;
    }

    public void registrarPago(Pago p) {
        pagos.add(p);
    }

    // CSV persistence
    public void guardarDatosCSV(String carpeta) throws ArchivoNoEncontradoException {
        try {
            File dir = new File(carpeta);
            if (!dir.exists()) dir.mkdirs();

            // clientes
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(new File(dir, "clientes.csv")))) {
                bw.write("id,nombre,email\n");
                for (Cliente c : clientes) {
                    bw.write(c.toCSV() + "\n");
                }
            }

            // alojamientos
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(new File(dir, "alojamientos.csv")))) {
                bw.write("codigo,nombre,ubicacion,precioPorNoche,tipo,extra1,extra2\n");
                for (Alojamiento a : alojamientos) {
                    bw.write(a.toCSV() + "\n");
                }
            }

            // reservas
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(new File(dir, "reservas.csv")))) {
                bw.write("idCliente,codigoAlojamiento,fechaEntrada,fechaSalida,totalReserva\n");
                for (Reserva r : reservas) {
                    bw.write(r.toCSV() + "\n");
                }
            }

            // pagos
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(new File(dir, "pagos.csv")))) {
                bw.write("idPago,monto,metodoPago,fechaPago\n");
                for (Pago p : pagos) {
                    bw.write(p.toCSV() + "\n");
                }
            }

        } catch (IOException e) {
            throw new ArchivoNoEncontradoException("Error al guardar archivos CSV: " + e.getMessage());
        }
    }

    public void cargarDatosCSV(String carpeta) throws ArchivoNoEncontradoException {
        File dir = new File(carpeta);
        if (!dir.exists() || !dir.isDirectory()) throw new ArchivoNoEncontradoException("Carpeta " + carpeta + " no encontrada.");

        // clientes
        File fClientes = new File(dir, "clientes.csv");
        if (fClientes.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(fClientes))) {
                String line = br.readLine(); // encabezado
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length >= 3) {
                        Cliente c = new Cliente(parts[0], parts[1], parts[2]);
                        clientes.add(c);
                    }
                }
            } catch (IOException e) {
                throw new ArchivoNoEncontradoException("Error leyendo clientes.csv: " + e.getMessage());
            }
        }

        // alojamientos
        File fAlojamientos = new File(dir, "alojamientos.csv");
        if (fAlojamientos.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(fAlojamientos))) {
                String line = br.readLine(); // header
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length >= 6) {
                        String codigo = parts[0];
                        String nombre = parts[1];
                        String ubicacion = parts[2];
                        double precio = Double.parseDouble(parts[3]);
                        String tipo = parts[4];
                        if ("Hotel".equalsIgnoreCase(tipo) && parts.length >= 7) {
                            int estrellas = Integer.parseInt(parts[5]);
                            boolean desayuno = Boolean.parseBoolean(parts[6]);
                            Hotel h = new Hotel(codigo, nombre, ubicacion, precio, estrellas, desayuno);
                            alojamientos.add(h);
                        } else if ("Apartamento".equalsIgnoreCase(tipo) && parts.length >= 7) {
                            int numHab = Integer.parseInt(parts[5]);
                            boolean parque = Boolean.parseBoolean(parts[6]);
                            Apartamento ap = new Apartamento(codigo, nombre, ubicacion, precio, numHab, parque);
                            alojamientos.add(ap);
                        } else if ("Cabana".equalsIgnoreCase(tipo) && parts.length >= 7) {
                            String zona = parts[5];
                            int cap = Integer.parseInt(parts[6]);
                            Cabana cb = new Cabana(codigo, nombre, ubicacion, precio, zona, cap);
                            alojamientos.add(cb);
                        }
                    }
                }
            } catch (IOException e) {
                throw new ArchivoNoEncontradoException("Error leyendo alojamientos.csv: " + e.getMessage());
            }
        }

        // reservas
        File fReservas = new File(dir, "reservas.csv");
        if (fReservas.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(fReservas))) {
                String line = br.readLine(); // header
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length >= 5) {
                        String idCliente = parts[0];
                        String codigoAloj = parts[1];
                        try {
                            LocalDate entrada = LocalDate.parse(parts[2]);
                            LocalDate salida = LocalDate.parse(parts[3]);
                            double total = Double.parseDouble(parts[4]);
                            Cliente c = buscarClientePorId(idCliente);
                            Alojamiento a = buscarAlojamientoPorCodigo(codigoAloj);
                            if (c != null && a != null) {
                                Reserva r = new Reserva(c, a, entrada, salida);
                                reservas.add(r);
                            }
                        } catch (DateTimeParseException | FechaInvalidaException ex) {
                            // skip registro inválido
                        }
                    }
                }
            } catch (IOException e) {
                throw new ArchivoNoEncontradoException("Error leyendo reservas.csv: " + e.getMessage());
            }
        }

        // pagos
        File fPagos = new File(dir, "pagos.csv");
        if (fPagos.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(fPagos))) {
                String line = br.readLine(); // header
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length >= 4) {
                        try {
                            String idPago = parts[0];
                            double monto = Double.parseDouble(parts[1]);
                            String metodo = parts[2];
                            // fecha ignorada al parsear por sencillez
                            Pago p = new Pago(idPago, monto, metodo);
                            pagos.add(p);
                        } catch (NumberFormatException ex) {
                            // skip
                        }
                    }
                }
            } catch (IOException e) {
                throw new ArchivoNoEncontradoException("Error leyendo pagos.csv: " + e.getMessage());
            }
        }
    }

    // Mostrar reservas
    public void mostrarReservas() {
        for (Reserva r : reservas) {
            r.mostrarInfo();
            System.out.println();
        }
    }
}
