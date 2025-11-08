public class EnviarMensajeSMS implements Mensajero {
    @Override
    public String enviarMensaje(String mensaje){
        System.out.println("Enviando Mensaje SMS");
        return mensaje;
    }
}
