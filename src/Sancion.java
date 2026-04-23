public class Sancion {
    private String fechaini;
    private String fechafin;
    private String motivo;
    private EstadoSan estado;

    public Sancion(String fechaini, String fechafin, String motivo) {
        this.fechaini = fechaini;
        this.fechafin = fechafin;
        this.motivo = motivo;
    }

    public String getFechaini() {
        return fechaini;
    }

    public String getFechafin() {
        return fechafin;
    }

    public String getMotivo() {
        return motivo;
    }

    public EstadoSan getEstado() {
        return estado;
    }
}
