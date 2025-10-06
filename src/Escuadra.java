import java.util.ArrayList;

class Escuadra {
    private String nombreEscuadra;
    private ArrayList<Jugador> jugadores;

    public Escuadra(String nombreEscuadra) {
        this.nombreEscuadra = nombreEscuadra;
        this.jugadores = new ArrayList<>();
    }

    public void agregarJugador(Jugador jugador) {
        jugadores.add(jugador);
        System.out.println("Jugador " + jugador.getNombre() + " se unió al escuadrón " + nombreEscuadra);
    }

    public void mostrarJugadores() {
        System.out.println("Escuadrón: " + nombreEscuadra);
        for (Jugador j : jugadores) {
            j.mostrarInfo();
        }
    }
}