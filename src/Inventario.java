import java.util.ArrayList;

class Inventario {
    private ArrayList<Arma> armas;

    public Inventario() {
        armas = new ArrayList<>();
    }

    public void agregarArma(Arma arma) {
        armas.add(arma);
        System.out.println("Se agregó al inventario: " + arma.getNombre());
    }

    public void mostrarArmas() {
        System.out.println("Inventario del jugador:");
        for (Arma a : armas) {
            a.mostrarInfo();
        }
    }
}