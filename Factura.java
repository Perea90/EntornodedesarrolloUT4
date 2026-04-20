public class Factura {

    public static double calcularPrecioTotal(double precio, int cantidad) {
        double total = precio * cantidad;
        if (cantidad > 10) {
            total = total - (total * 0.1);
        }
        return total;
    }

    public static void imprimirFactura(String nombre, double precio, int cantidad) {
        double total = calcularPrecioTotal(precio, cantidad);

        System.out.println("Cliente: " + nombre);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio unitario: " + precio);
        System.out.println("Total a pagar: " + total);
    }

    public static void main(String[] args) {
        imprimirFactura("Juan", 15.0, 12);
    }
}