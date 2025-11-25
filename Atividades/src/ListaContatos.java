import java.util.ArrayList;
import java.util.List;

public class ListaContatos {
    private List<Contato> lista = new ArrayList<>();

    public void add(Contato c) {
        lista.add(c);
    }

    public List<Contato> getLista() {
        return lista;
    }

    public void setLista(List<Contato> lista) {
        this.lista = lista;
    }
}
