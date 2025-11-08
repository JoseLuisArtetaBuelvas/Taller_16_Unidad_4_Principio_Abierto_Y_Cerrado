//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class InstanciarValorFinal {
    public static void main(String[] args) {
        Descuento50PorCiento descuento = new Descuento50PorCiento();
        CarritoDeCompra carritoDeCompra = new CarritoDeCompra(descuento);
        double total = 50000;
        double precioFinal = carritoDeCompra.getPrecioFinal(total);
        System.out.println("Precio final es: " + precioFinal);
    }
}