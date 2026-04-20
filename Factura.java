/**
 * Clase que representa una factura sencilla.
 * Permite calcular el precio total de una compra y mostrar los datos por pantalla.
 */
public class Factura {

    /**
     * Calcula el subtotal de la compra sin aplicar descuentos.
     *
     * @param precioUnitario precio de cada producto
     * @param cantidad número de unidades compradas
     * @return subtotal sin descuento
     */
    public static double calcularSubtotal(double precioUnitario, int cantidad) {
        return precioUnitario * cantidad;
    }

    /**
     * Aplica un descuento del 10% si la cantidad es mayor que 10.
     *
     * @param subtotal importe antes del descuento
     * @param cantidad número de unidades compradas
     * @return total con descuento aplicado si corresponde
     */
    public static double aplicarDescuento(double subtotal, int cantidad) {
        if (cantidad > 10) {
            return subtotal - (subtotal * 0.10);
        }
        return subtotal;
    }

    /**
     * Calcula el precio total final de la compra.
     *
     * @param precioUnitario precio de cada producto
     * @param cantidad número de unidades compradas
     * @return total final a pagar
     */
    public static double calcularPrecioTotal(double precioUnitario, int cantidad) {
        double subtotal = calcularSubtotal(precioUnitario, cantidad);
        return aplicarDescuento(subtotal, cantidad);
    }

    /**
     * Muestra por pantalla los datos de la factura.
     *
     * @param nombreCliente nombre del cliente
     * @param precioUnitario precio de cada producto
     * @param cantidad número de unidades compradas
     */
    public static void mostrarFactura(String nombreCliente, double precioUnitario, int cantidad) {
        double totalFinal = calcularPrecioTotal(precioUnitario, cantidad);

        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio unitario: " + precioUnitario);
        System.out.println("Total a pagar: " + totalFinal);
    }

    /**
     * Método principal de ejecución del programa.
     *
     * @param args argumentos de entrada del programa
     */
    public static void main(String[] args) {
        mostrarFactura("Juan", 15.0, 12);
    }
}