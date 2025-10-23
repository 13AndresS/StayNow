import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/*
 Clase Reserva
 Autor: Andres Felipe Corredor Huertas
*/
public class Reserva {
    private Cliente cliente;
    private Alojamiento alojamiento;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private double totalReserva;

    public Reserva(Cliente cliente, Alojamiento alojamiento, LocalDate fechaEntrada, LocalDate fechaSalida) throws FechaInvalidaException {
        this.cliente = cliente;
        this.alojamiento = alojamiento;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        if (fechaSalida.isBefore(fechaEntrada) || fechaSalida.isEqual(fechaEntrada)) {
            throw new FechaInvalidaException("La fecha de salida debe ser posterior a la de entrada.");
        }
        this.totalReserva = calcularTotal();
    }

    public int calcularDias() {
        return (int) ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);
    }

    public double calcularTotal() {
        int dias = calcularDias();
        return alojamiento.calcularCostoEstadia(dias);
    }

    public String toCSV() {
        StringBuilder sb = new StringBuilder();
        sb.append(cliente.getId()).append(",");
        sb.append(alojamiento.getCodigo()).append(",");
        sb.append(fechaEntrada.toString()).append(",");
        sb.append(fechaSalida.toString()).append(",");
        sb.append(totalReserva);
        return sb.toString();
    }

    public void mostrarInfo() {
        System.out.println("--- Reserva ---");
        cliente.mostrarInfo();
        alojamiento.mostrarInfo();
        System.out.println("Fecha entrada: " + fechaEntrada);
        System.out.println("Fecha salida: " + fechaSalida);
        System.out.println("Días: " + calcularDias());
        System.out.println("Total (COP): " + totalReserva);
    }

    // getters
    public Cliente getCliente() { return cliente; }
    public Alojamiento getAlojamiento() { return alojamiento; }
    public LocalDate getFechaEntrada() { return fechaEntrada; }
    public LocalDate getFechaSalida() { return fechaSalida; }
    public double getTotalReserva() { return totalReserva; }
}
