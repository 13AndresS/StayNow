/*
 Subclase Hotel
 Autor: Andres Felipe Corredor Huertas
*/
public class Hotel extends Alojamiento {
    private int estrellas;
    private boolean servicioDesayuno;

    public Hotel(String codigo, String nombre, String ubicacion, double precioPorNoche, int estrellas, boolean servicioDesayuno) {
        super(codigo, nombre, ubicacion, precioPorNoche);
        this.estrellas = estrellas;
        this.servicioDesayuno = servicioDesayuno;
    }

    @Override
    public double calcularCostoEstadia(int dias) {
        double base = precioPorNoche * dias;
        // recargo por estrellas
        double recargo = base * (estrellas * 0.03); // 3% por estrella
        // desayuno agrega 10% del total
        double desayuno = servicioDesayuno ? base * 0.10 : 0;
        return base + recargo + desayuno;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Estrellas: " + estrellas);
        System.out.println("Servicio desayuno: " + (servicioDesayuno ? "Sí" : "No"));
    }

    @Override
    public String toCSV() {
        return super.toCSV() + ",Hotel," + estrellas + "," + servicioDesayuno;
    }
}
