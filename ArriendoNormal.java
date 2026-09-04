public class ArriendoNormal extends Arriendo {
    public ArriendoNormal(String codigo, String cliente, int horas) {
        super(codigo, cliente, horas);

    }
    @Override
    public double calcularTotal() {
        return getHoras() * 3000;
    }

    @Override
    public String getTipo() {
        return "Normal";
    }
}
