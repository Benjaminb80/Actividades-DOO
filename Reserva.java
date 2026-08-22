public class Reserva {
    private String producto;
    private double precio;
    private int cantidadDisponible;


    public Reserva(String producto, double precio, int cantidadDisponible) {
        this.producto = producto;
        this.precio = precio;
        this.cantidadDisponible = cantidadDisponible;
    }

    public void mostrarInformacion() {
        System.out.println("----------------------------------------");
        System.out.println("Producto: " + producto);
        System.out.println("Precio unitario: $" + precio);
        System.out.println("Cantidad disponible: " + cantidadDisponible);
        System.out.println("----------------------------------------");
    }

    public void reservar(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("Error: La cantidad a reservar debe ser mayor a 0.");
        } else if (cantidad > cantidadDisponible) {
            System.out.println("Error: No hay suficiente stock para reservar " + cantidad + " unidades de " + producto + ".");
        } else {
            cantidadDisponible -= cantidad;
            System.out.println("¡Reserva exitosa! Se reservaron " + cantidad + " unidad(es) de " + producto + ".");
            // Condición difícil: Mostrar stock restante
            System.out.println("Stock restante de " + producto + ": " + cantidadDisponible);
        }
    }


    public double calcularTotal(int cantidad) {
        if (cantidad <= 0 || cantidad > cantidadDisponible) {
            System.out.println("Error: Cantidad no válida para calcular total.");
            return 0.0;
        }
        return precio * cantidad;
    }

    public double calcularTotal(int cantidad, double porcentajeDescuento) {

        double subtotal = calcularTotal(cantidad);

        if (subtotal == 0.0) {
            return 0.0;
        }

        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            System.out.println("Error: El porcentaje de descuento no es válido.");
            return subtotal;
        }

        double descuento = subtotal * (porcentajeDescuento / 100.0);
        return subtotal - descuento;
    }

    public String getProducto() {
        return producto;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }
}