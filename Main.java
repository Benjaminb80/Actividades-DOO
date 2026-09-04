import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmpresaBicicletas empresa = new EmpresaBicicletas();
        int opcion = 0;

        // Bucle continuo para el menú de navegación
        do {
            System.out.println("\n=== SISTEMA DE ARRIENDO DE BICICLETAS ===");
            System.out.println("1. Registrar arriendo");
            System.out.println("2. Listar arriendos");
            System.out.println("3. Buscar arriendo por código");
            System.out.println("4. Ver resumen");
            System.out.println("5. Eliminar arriendo por código");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        System.out.print("Ingrese código de arriendo: ");
                        String codigo = scanner.nextLine();

                        System.out.print("Ingrese nombre del cliente: ");
                        String cliente = scanner.nextLine();

                        System.out.print("Ingrese horas de uso: ");
                        int horas = Integer.parseInt(scanner.nextLine());

                        // Regla de negocio: Horas inválidas
                        if (horas <= 0) {
                            throw new Exception("Error: Las horas deben ser mayores a 0.");
                        }

                        System.out.print("Tipo de bicicleta (1: Normal | 2: Eléctrica): ");
                        int tipo = Integer.parseInt(scanner.nextLine());

                        Arriendo nuevoArriendo;
                        if (tipo == 1) {
                            nuevoArriendo = new ArriendoNormal(codigo, cliente, horas);
                        } else if (tipo == 2) {
                            nuevoArriendo = new ArriendoElectrico(codigo, cliente, horas);
                        } else {
                            throw new Exception("Error: Tipo de bicicleta inválido.");
                        }

                        empresa.registrarArriendo(nuevoArriendo);
                        break;

                    case 2:
                        empresa.listarArriendos();
                        break;

                    case 3:
                        System.out.print("Ingrese el código a buscar: ");
                        String codBuscar = scanner.nextLine();
                        Arriendo a = empresa.buscarArriendo(codBuscar);
                        System.out.println(a.mostrarDetalle());
                        break;

                    case 4:
                        empresa.verResumen();
                        break;

                    case 5:
                        System.out.print("Ingrese el código a eliminar: ");
                        String codEliminar = scanner.nextLine();
                        empresa.eliminarArriendo(codEliminar);
                        break;

                    case 6:
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error de formato: Debe ingresar un número entero válido.");
            } catch (Exception e) {
                // Captura las excepciones lanzadas con los mensajes del sistema
                System.out.println(e.getMessage());
            }

        } while (opcion != 6);

        scanner.close();
    }
}