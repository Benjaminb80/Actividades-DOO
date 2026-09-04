import java.util.ArrayList;

// Definición de la Interfaz pedida en las reglas técnicas
interface GestionArriendos {
    void registrarArriendo(Arriendo a) throws Exception;
    void listarArriendos();
    Arriendo buscarArriendo(String codigo) throws Exception;
    void eliminarArriendo(String codigo) throws Exception;
    void verResumen();
}

// Clase que gestiona los datos e implementa el contrato de la interfaz
public class EmpresaBicicletas implements GestionArriendos {
    // Colección dinámica para almacenar objetos de la jerarquía Arriendo
    private ArrayList<Arriendo> listaArriendos;

    public EmpresaBicicletas() {
        this.listaArriendos = new ArrayList<>();
    }

    @Override
    public void registrarArriendo(Arriendo a) throws Exception {
        // Validar si el código ya existe
        for (Arriendo arriendo : listaArriendos) {
            if (arriendo.getCodigo().equalsIgnoreCase(a.getCodigo())) {
                throw new Exception("Error: El código '" + a.getCodigo() + "' ya está registrado.");
            }
        }
        listaArriendos.add(a);
        System.out.println("Arriendo registrado exitosamente.");
    }

    @Override
    public void listarArriendos() {
        if (listaArriendos.isEmpty()) {
            System.out.println("No hay arriendos registrados.");
            return;
        }
        for (Arriendo a : listaArriendos) {
            System.out.println(a.mostrarDetalle());
        }
    }

    @Override
    public Arriendo buscarArriendo(String codigo) throws Exception {
        for (Arriendo a : listaArriendos) {
            if (a.getCodigo().equalsIgnoreCase(codigo)) {
                return a;
            }
        }
        // Si termina el ciclo sin retornar nada, lanza excepción
        throw new Exception("Error: El código '" + codigo + "' no fue encontrado.");
    }

    @Override
    public void eliminarArriendo(String codigo) throws Exception {
        // Buscamos el arriendo; si no existe, la línea siguiente lanzará la excepción
        Arriendo encontrado = buscarArriendo(codigo);
        listaArriendos.remove(encontrado);
        System.out.println("Arriendo eliminado exitosamente.");
    }

    @Override
    public void verResumen() {
        int totalArriendos = listaArriendos.size();
        double ingresoTotal = 0;

        for (Arriendo a : listaArriendos) {
            // Aplicación de Polimorfismo: a.calcularTotal() usa la fórmula según corresponda
            ingresoTotal += a.calcularTotal();
        }

        System.out.println("--- RESUMEN DE VENTAS ---");
        System.out.println("Total de arriendos registrados: " + totalArriendos);
        System.out.println("Ingreso total estimado: $" + (int)ingresoTotal);
    }
}