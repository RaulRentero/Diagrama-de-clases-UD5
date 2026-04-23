public class MaterialesAudiovisuales extends Recursos {
    private final int duracion;
    private final String genero;

    public MaterialesAudiovisuales(int codigo, String titulo, String anioPublicacion, Estado estado, int duracion, String genero) {
        super(codigo, titulo, anioPublicacion, estado);
        this.duracion = duracion;
        this.genero = genero;
    }


    public int getDuracion() {
        return duracion;
    }

    public String getGenero() {
        return genero;
    }
}
