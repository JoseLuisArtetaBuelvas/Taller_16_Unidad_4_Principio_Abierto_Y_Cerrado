public class CarritoDeCompra {
    private Descuentos descuentos;
    public CarritoDeCompra(Descuentos descuentos) {
        this.descuentos = descuentos;
    }

    public double getPrecioFinal(double total){
        double montoDescuento = descuentos.calcularMonto(total);
        return total - montoDescuento;
    }
}
