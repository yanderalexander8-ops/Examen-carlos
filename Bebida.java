public class Bebida extends Itemmenu {
    private int volumenML;
    public Bebida(String id, String nombre, double precio, int volumenML) {
        super(id, nombre, precio);
        this.volumenML = volumenML;

    }
    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() +
        "| Volumen: " + volumenML + "ml";
    }
}