package ClasesArrayList;

import Clases.RegistroEmpleado;
import java.util.ArrayList;

public class ListaRE {

    ArrayList<RegistroEmpleado> registroList = new ArrayList<>();

    public void agregar(RegistroEmpleado rh) {
        registroList.add(rh);
    }

    public void eliminar(RegistroEmpleado rh) {
        registroList.remove(rh);
    }

    public int tamaño() {
        return registroList.size();
    }

    public RegistroEmpleado obtener(int i) {
        return registroList.get(i);
    }

}
