import java.util.List;

public class Socio {
    private int id;
    private String nombre;
    private int dni;
    private String direccion;
    private int telefono;
    private List<Prestamo> prestamosActivos;
    private List<Prestamo> prestamosHistoricos;
    private List<Reserva> reservas;
    private List<Sancion> sanciones;

    public Socio(int id, int dni, String nombre, String direccion, int telefono) {
        this.id = id;
        this.dni = dni;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDni() {
        return dni;
    }

    public String getDireccion() {
        return direccion;
    }

    public int getTelefono() {
        return telefono;
    }

    public List<Prestamo> getPrestamosActivos() {
        return prestamosActivos;
    }

    public List<Prestamo> getPrestamosHistoricos() {
        return prestamosHistoricos;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public List<Sancion> getSanciones() {
        return sanciones;
    }
}
