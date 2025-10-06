import java.util.ArrayList;

class Mapa {
    private String nombreMapa;
    private ArrayList<ZonaSegura> zonas;

    public Mapa(String nombreMapa) {
        this.nombreMapa = nombreMapa;
        zonas = new ArrayList<>();
    }

    public void agregarZona(String nombreZona) {
        zonas.add(new ZonaSegura(nombreZona));
    }

    public void mostrarZonas() {
        System.out.println("Mapa: " + nombreMapa);
        for (ZonaSegura z : zonas) {
            z.mostrarInfo();
        }
    }
}