/*
 Subclase Apartamento
 Autor: Andres Felipe Corredor Huertas
*/
public class Apartamento extends Alojamiento {
    private int numHabitaciones;
    private boolean tieneParqueadero;

    public Apartamento(String codigo, String nombre, String ubicacion, double precioPorNoche, int numHabitaciones, boolean tieneParqueadero) {
        super(codigo, nombre, ubicacion, precioPorNoche);
        this.numHabitaciones = numHabitaciones;
        this.tieneParqueadero = tieneParqueadero;
    }

    @Override
    public double calcularCostoEstadia(int dias) {
        double base = precioPorNoche * dias;
        // descuento por más habitaciones (10% si >2 habitaciones)
        double descuento = numHabitaciones > 2 ? base * 0.10 : 0;
        // cargo por parqueadero fijo por noche
        double parqueadero = tieneParqueadero ? 15000 * dias : 0; // COP
        return base - descuento + parqueadero;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Número de habitaciones: " + numHabitaciones);
        System.out.println("Parqueadero: " + (tieneParqueadero ? "Sí" : "No"));
    }

    @Override
    public String toCSV() {
        return super.toCSV() + ",Apartamento," + numHabitaciones + "," + tieneParqueadero;
    }
}
