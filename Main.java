public class Main {
    public static void main(String[] args) {
        Reserva res1 = new Reserva("Laptop Gaming", 1200.0, 10);
        Reserva res2 = new Reserva("Audífonos Bluetooth", 80.0, 5);

        System.out.println("=== DEMOSTRACIÓN RESERVA 1 ===");
        res1.mostrarInformacion();


        System.out.println("Total por 3 Laptops (sin descuento): $" + res1.calcularTotal(3));
        System.out.println("Total por 3 Laptops (con 10% descuento): $" + res1.calcularTotal(3, 10.0));


        System.out.println("\nProcesando reserva válida...");
        res1.reservar(3);

        System.out.println("\nProcesando reserva inválida (supera stock)...");
        res1.reservar(15);

        System.out.println("\nProcesando reserva inválida (cantidad <= 0)...");
        res1.reservar(-2);

        System.out.println("\n=== DEMOSTRACIÓN RESERVA 2 ===");
        res2.mostrarInformacion();


        System.out.println("Total por 2 Audífonos (sin descuento): $" + res2.calcularTotal(2));
        System.out.println("Total por 2 Audífonos (con 15% descuento): $" + res2.calcularTotal(2, 15.0));

        System.out.println("\nProcesando reserva válida...");
        res2.reservar(2);

        System.out.println("\nEstado final del producto 2:");
        res2.mostrarInformacion();
    }
}