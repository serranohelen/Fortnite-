class Jugador {
    private String nombre;

    public Jugador(String nombre) {
        this.nombre = nombre;
    }

    public void mostrarInfo() {
        System.out.println("Jugador: " + nombre);
    }

    public String getNombre() {
        return nombre;
    }
}

