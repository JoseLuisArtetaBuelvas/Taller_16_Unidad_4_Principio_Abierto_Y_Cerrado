public class EnviarMensajeCorreo implements Mensajero{
    @Override
    public String enviarMensaje(String mensaje){
        System.out.println("Enviando Mensaje Correo");
        return mensaje;
    }
}
