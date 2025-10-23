// Excepción para archivos no encontrados al cargar/guardar CSV
//** Autor: Andres Felipe Corredor Huertas
public class ArchivoNoEncontradoException extends Exception {
    public ArchivoNoEncontradoException(String message) {
        super(message);
    }
}
