public class Prestamo {
    private String fechaini;
    private String fechafin;
    private Recursos productos;
    private EstadoPre estado;

    public Prestamo(String fechaini, String fechafin, Recursos productos) {
        this.fechaini = fechaini;
        this.fechafin = fechafin;
        this.productos = productos;
    }

    public String getFechaini() {
        return fechaini;
    }

    public String getFechafin() {
        return fechafin;
    }

    public Recursos getProductos() {
        return productos;
    }

    public EstadoPre getEstado() {
        return estado;
    }
}
