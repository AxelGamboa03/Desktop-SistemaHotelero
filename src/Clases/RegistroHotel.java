package Clases;

public class RegistroHotel {
    
    private String apellido;
    private String nombre;
    private String dni;
    private String tipoEstancia;
    private int dias;
    private String tipoPago;

    public RegistroHotel() {
    }

    public RegistroHotel(String apellido,String nombre ,String dni, String tipoEstancia, int dias, String tipoPago) {
        this.apellido = apellido;
        this.nombre = nombre;       
        this.dni = dni;
        this.tipoEstancia = tipoEstancia;
        this.dias = dias;
        this.tipoPago = tipoPago;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getTipoEstancia() {
        return tipoEstancia;
    }

    public void setTipoEstancia(String tipoEstancia) {
        this.tipoEstancia = tipoEstancia;
    }

    public Integer getDias() {
        return dias;
    }

    public void setDias(int dias) {
        this.dias = dias;
    }

    public String getTipoPago() {
        return tipoPago;
    }

    public void setTipoPago(String tipoPago) {
        this.tipoPago = tipoPago;
    }

    public Integer calcularDiaEstancia() {

        if (getTipoEstancia().equalsIgnoreCase("Económica")) {
            return 50;
        }
        if (getTipoEstancia().equalsIgnoreCase("Estándar")) {
            return 80;
        }
        if (getTipoEstancia().equalsIgnoreCase("Confort")) {
            return 100;
        }      
        if (getTipoEstancia().equalsIgnoreCase("Superior")) {
            return 130;
        }
        if (getTipoEstancia().equalsIgnoreCase("De Lujo")) {
            return 180;
        }
        if (getTipoEstancia().equalsIgnoreCase("Suite Junior")) {
            return 250;
        }
        if (getTipoEstancia().equalsIgnoreCase("Suite Ejecutiva")) {
            return 350;
        }
        if (getTipoEstancia().equalsIgnoreCase("Suite Presidencial")) {
            return 500;
        }
        if (getTipoEstancia().equalsIgnoreCase("Clásica")) {
            return 90;
        }
        if (getTipoEstancia().equalsIgnoreCase("Moderna")) {
            return 120;
        }
        if (getTipoEstancia().equalsIgnoreCase("Elegante")) {
            return 200;
        }
        if (getTipoEstancia().equalsIgnoreCase("Temática")) {
            return 150;
        }
        return 0;
    }

    public Integer calcularMonto() {

        return getDias() * calcularDiaEstancia();

    }

    public double obtenerDescuento() {

        if (getDias() >= 10) {
            return 0.2;
        }
        if (getDias() >= 8) {
            return 0.15;
        }
        if (getDias() >= 4) {
            return 0.1;
        }
        if (getDias() >= 2) {
            return 0.05;
        }
        return 0;
    }

    public Double calcularDescuento() {
        return calcularMonto() * obtenerDescuento();
    }

    public Double calcularNeto() {
        return calcularMonto() - calcularDescuento();
    }
}
