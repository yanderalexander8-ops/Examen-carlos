
import java.util.ArrayList;

public class GestorPedidos {

    private ArrayList<Itemmenu> ListaItems = new ArrayList<>();

    public void agregarItem(Itemmenu item) {
        ListaItems.add(item);
    }

    public ArrayList<Itemmenu> getListaItems() {
        return listaItems;
    }
}
