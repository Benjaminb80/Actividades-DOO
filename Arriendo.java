public abstract class Arriendo {
    private String codigo;
    private String cliente;
    private int horas;

    public Arriendo(String codigo, String cliente, int horas) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.horas = horas;

    }
    public String getCodigo() {
        return codigo;


    }

    public String getCliente() {
        return cliente;
    }

    public int getHoras() {
        return horas;
    }

    public double calcularTotal() {
        return 0;
    }

    public abstract String getTipo();

    public String mostrarDetalle() {
        return "Codigo: " + codigo + ", Cliente: " + cliente + ", Horas: " + horas;
    }
}
