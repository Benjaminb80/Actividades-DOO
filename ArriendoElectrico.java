public class ArriendoElectrico extends Arriendo{
    public ArriendoElectrico(String codigo, String cliente, int horas) {
        super(codigo, cliente, horas);
    }

    @Override
    public double calcularTotal() {
        return (getHoras() * 5000) + 2000;
    }

    @Override
    public String getTipo() {
        return "Electrico";
    }
}
