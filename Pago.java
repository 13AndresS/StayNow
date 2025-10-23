import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/*
 Clase Pago
 Autor: Andres Felipe Corredor Huertas
*/
public class Pago {
    private String idPago;
    private double monto; // en COP
    private String metodoPago;
    private LocalDateTime fechaPago;

    public Pago(String idPago, double monto, String metodoPago) {
        this.idPago = idPago;
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.fechaPago = LocalDateTime.now();
    }

    public void registrarPago() {
        // en un sistema real aquí iría integración con pasarela
        System.out.println("Pago registrado: " + idPago + " Monto (COP): " + monto + " Metodo: " + metodoPago + " Fecha: " + fechaPago.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
    }

    public String toCSV() {
        return String.join(",", idPago, String.valueOf(monto), metodoPago, fechaPago.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
    }

    // getters
    public String getIdPago() { return idPago; }
    public double getMonto() { return monto; }
    public String getMetodoPago() { return metodoPago; }
    public LocalDateTime getFechaPago() { return fechaPago; }
}
