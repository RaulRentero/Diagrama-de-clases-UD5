public class Revistas extends Recursos {
    private final int numEdicion;
    private final String periodicidad;

    public Revistas(int codigo, String titulo, String anioPublicacion, Estado estado, int numEdicion, String periodicidad) {
        super(codigo, titulo, anioPublicacion, estado);

        this.numEdicion = numEdicion;
        this.periodicidad = periodicidad;
    }


    public int getNumEdicion() {
        return numEdicion;
    }

    public String getPeriodicidad() {
        return periodicidad;
    }
}
