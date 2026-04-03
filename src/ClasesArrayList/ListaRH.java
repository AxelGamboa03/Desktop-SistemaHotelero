package ClasesArrayList;

import Clases.RegistroHotel;
import java.util.ArrayList;

public class ListaRH {

    ArrayList<RegistroHotel> registroList = new ArrayList<>();

    public void agregar(RegistroHotel rh) {
        registroList.add(rh);
    }

    public void eliminar(RegistroHotel rh) {
        registroList.remove(rh);
    }

    public int tamaño() {
        return registroList.size();
    }

    public RegistroHotel obtener(int i) {
        return registroList.get(i);
    }

}
