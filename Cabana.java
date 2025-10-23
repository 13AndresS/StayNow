/*
 Subclase Cabaña
 Autor: Andres Felipe Corredor Huertas
*/
public class Cabana extends Alojamiento {
    private String zona;
    private int capacidadPersonas;

    public Cabana(String codigo, String nombre, String ubicacion, double precioPorNoche, String zona, int capacidadPersonas) {
        super(codigo, nombre, ubicacion, precioPorNoche);
        this.zona = zona;
        this.capacidadPersonas = capacidadPersonas;
    }

    @Override
    public double calcularCostoEstadia(int dias) {
        double base = precioPorNoche * dias;
        // descuento por mayor capacidad
        double descuento = capacidadPersonas > 6 ? base * 0.15 : 0;
        // zonas especiales (por ejemplo 'costa' añade 5%)
        double zonaRecargo = "costa".equalsIgnoreCase(zona) ? base * 0.05 : 0;
        return base - descuento + zonaRecargo;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Zona: " + zona);
        System.out.println("Capacidad personas: " + capacidadPersonas);
    }

    @Override
    public String toCSV() {
        return super.toCSV() + ",Cabana," + zona + "," + capacidadPersonas;
    }
}
