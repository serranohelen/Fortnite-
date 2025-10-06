public class MainComposicion {
    public static void main(String[] args) {
        Mapa mapa = new Mapa("LA ISLA");

        mapa.agregarZona("Zona 1: Centro");
        mapa.agregarZona("Zona 2: Bosque ");

        mapa.mostrarZonas();
    }
}