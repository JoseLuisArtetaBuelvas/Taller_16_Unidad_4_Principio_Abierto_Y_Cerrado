public class InstanciarMensaje {
    public static void main(String[] args) {
        EnviarMensajeCorreo enviarMensajeCorreo = new EnviarMensajeCorreo();
        GestorMensajes gestorMensajes = new GestorMensajes(enviarMensajeCorreo);
        String mensaje = "Este es el mensaje que voy a enviar";
        String mensajeEnviado = gestorMensajes.getMensaje(mensaje);
        System.out.println("El mensaje enviado es: " + mensajeEnviado);
    }
}
