public class Main {
    public static void main(String[] args) {

        GestorPedidos gestor = new GestorPedidos();

        // Datos iniciales
        PlatoComida plato1 = new PlatoComida("P1", "Hamburguesa", 75.50, false);
        PlatoComida plato2 = new PlatoComida("P2", "Ensalada Vegana", 60.00, true);

        Bebida bebida1 = new Bebida("B1", "Jugo de Naranja", 25.00, 500);
        Bebida bebida2 = new Bebida("B2", "Refresco", 18.00, 355);

        // Agregar al pedido
        gestor.agregarItem(plato1);
        gestor.agregarItem(plato2);
        gestor.agregarItem(bebida1);
        gestor.agregarItem(bebida2);

        // Mostrar pedido final y calcular total
        double total = 0;
        System.out.println("===== Pedido Final =====");
        for (Itemmenu item : gestor.getListaItems()) {
            System.out.println(item.obtenerDetalles());
            total += item.getPrecio();
        }

        System.out.println("\nTotal a pagar: $" + total);
    }
}