public class Descuento50PorCiento implements Descuentos{
    @Override
    public double calcularMonto(double valor){
        return valor * 0.50;
    }
}
