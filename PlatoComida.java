public class PlatoComida extends Itemmenu {
    private boolean esvegetariano;
    public PlatoComida(String id, String nombre, double precio, boolean esvegetariano) {
        super(id, nombre, precio);
        this.esvegetariano = esvegetariano;
    }

    @Override

    public String obtenerDetalles() {
        return super.obtenerDetalles() +
        " | Vegetariano: " + (esvegetariano ? "Si" : "No");
    } 
}