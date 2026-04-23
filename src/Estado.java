public interface Estado {
    EstadoPro estado = EstadoPro.DISPONIBLE;

    EstadoPro verEstado();
    void pestar();
    void devolver();
    void reservar();
}
