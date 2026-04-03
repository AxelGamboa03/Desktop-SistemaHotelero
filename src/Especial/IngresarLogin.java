package Especial;

public class IngresarLogin {

    public static String nombreUsuario;

    public static boolean verificarIngreso(String nombre, String password) {
        String usuarios[] = {"DAVIS", "JHENER", "MARCO", "JOEL"};
        String inicio[] = {"Davis Pariona", "Jhener Gamboa", "Marco Castillo", "Joel Quiñones"};
        String passw[] = {"12345", "54321", "66666", "77777"};

        if (!nombre.isEmpty() || !password.isEmpty()) {
            for (int i = 0; i < usuarios.length; i++) {
                if (nombre.equalsIgnoreCase(usuarios[i]) && password.equalsIgnoreCase(passw[i])) {
                    nombreUsuario = inicio[i];
                    return true;
                }
            }
        }
        return false;
    }

}
