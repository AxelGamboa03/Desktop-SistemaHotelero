package Clases;

public class RegistroEmpleado {

    private String id;
    private String apellido;
    private String nombre;
    private String cargo;
    private String turno;
    private String fechaEntrada;
    private String fechaSalida;

    public RegistroEmpleado() {
    }

    public RegistroEmpleado(String id, String apellido, String nombre, String turno, String cargo, String fechaEntrada, String fechaSalida) {
        this.id = id;
        this.apellido = apellido;
        this.nombre = nombre;
        this.cargo = cargo;
        this.turno = turno;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public String getFechaEntrada() {
        return fechaEntrada;
    }

    public void setFechaEntrada(String fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public String getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(String fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public int getFechaEntradaNumero() {
        if (fechaEntrada != null && fechaEntrada.length() >= 2) {
            String fecha = fechaEntrada.substring(0, 2);
            return Integer.parseInt(fecha);
        }
        return 0;
    }

    public int getFechaSalidaNumero() {
        if (fechaSalida != null && fechaSalida.length() >= 2) {
            String fecha = fechaSalida.substring(0, 2);
            return Integer.parseInt(fecha);
        }
        return 0;
    }

    public int calcularHorasExtras() {
        if ((getFechaSalidaNumero() - getFechaEntradaNumero()) > 8) {
            int hExtras = (getFechaSalidaNumero() - getFechaEntradaNumero()) - 8;
            return hExtras;
        }
        return 0;
    }

    public int calcularHorasTotales() {
        return (getFechaSalidaNumero() - getFechaEntradaNumero());
    }
}
