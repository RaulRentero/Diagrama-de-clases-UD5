public class Recursos implements Estado {
    private int codigo;
    private String titulo;
    private String anioPublicacion;
    private Estado estado;

    public Recursos(int codigo, String titulo, String anioPublicacion, Estado estado) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.anioPublicacion = anioPublicacion;
        this.estado = estado;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAnioPublicacion() {
        return anioPublicacion;
    }

    public Estado getEstado() {
        return estado;
    }


    @Override
    public EstadoPro verEstado() {
        return null;
    }

    @Override
    public void pestar() {

    }

    @Override
    public void devolver() {

    }

    @Override
    public void reservar() {

    }
}
