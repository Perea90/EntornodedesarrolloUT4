public class Factura {

    public static double calcularSubtotal(double precioUnitario, int cantidad) {
        return precioUnitario * cantidad;
    }

    public static double aplicarDescuento(double subtotal, int cantidad) {
        if (cantidad > 10) {
            return subtotal - (subtotal * 0.10);
        }
        return subtotal;
    }

    public static double calcularPrecioTotal(double precioUnitario, int cantidad) {
        double subtotal = calcularSubtotal(precioUnitario, cantidad);
        return aplicarDescuento(subtotal, cantidad);
    }

    public static void mostrarFactura(String nombreCliente, double precioUnitario, int cantidad) {
        double totalFinal = calcularPrecioTotal(precioUnitario, cantidad);

        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio unitario: " + precioUnitario);
        System.out.println("Total a pagar: " + totalFinal);
    }

    public static void main(String[] args) {
        mostrarFactura("Juan", 15.0, 12);
    }
}