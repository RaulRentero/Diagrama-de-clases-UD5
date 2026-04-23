public class Libros extends Recursos {
    private final int isbn;
    private final String autor;
    private final int numPaginas;

    public Libros(int codigo, String titulo, String anioPublicacion, Estado estado, int isbn, String autor, int numPaginas) {
        super(codigo, titulo, anioPublicacion, estado);
        this.isbn = isbn;
        this.autor = autor;
        this.numPaginas = numPaginas;
    }


    public int getIsbn() {
        return isbn;
    }

    public int getNumPaginas() {
        return numPaginas;
    }

    public String getAutor() {
        return autor;
    }
}
