public class MainAsociacion {
    public static void main(String[] args) {
        Jugador j1 = new Jugador("Helen");
        Jugador j2 = new Jugador("Gary");

        Escuadra escuadra = new Escuadra("Los Aprendices");
        escuadra.agregarJugador(j1);
        escuadra.agregarJugador(j2);

        escuadra.mostrarJugadores();
    }
}