// Excepción cuando no se encuentra un cliente
//** Autor: Andres Felipe Corredor Huertas
public class ClienteNoEncontradoException extends Exception {
    public ClienteNoEncontradoException(String message) {
        super(message);
    }
}
