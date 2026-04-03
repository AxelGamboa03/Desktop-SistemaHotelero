package ClasesArrayList;

import Clases.RegistroInventario;
import java.util.ArrayList;

public class ListaRI {
    
    ArrayList<RegistroInventario> registroList = new ArrayList<>();
    
    public void agregar(RegistroInventario rh) {
        registroList.add(rh);
    }

    public void eliminar(RegistroInventario rh) {
        registroList.remove(rh);
    }

    public int tamaño() {
        return registroList.size();
    }

    public RegistroInventario obtener(int i) {
        return registroList.get(i);
    }
}
