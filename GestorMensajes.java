public class GestorMensajes {
    private Mensajero mensaje;
    public  GestorMensajes(Mensajero mensaje) {
        this.mensaje = mensaje;
    }

    public String getMensaje(String mensaje) {
        return this.mensaje.enviarMensaje(mensaje);
    }
}
