import java.util.List;

public class Biblioteca {
    private String nombre;
    private String direccion;
    private List<Socio> socios;
    private List<Prestamo> prestamos;
    private List<Reserva> reservas;
    private List<Recursos> recursos;

    public Biblioteca(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public List<Socio> getSocios() {
        return socios;
    }

    public List<Prestamo> getPrestamos() {
        return prestamos;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public List<Recursos> getRecursos() {
        return recursos;
    }
}
