public class MainAgregacion {
    public static void main(String[] args) {
        Arma rifle = new Arma("Rifle de Asalto");
        Arma escopeta = new Arma("Escopeta de dos tiros");

        Inventario inv = new Inventario();
        inv.agregarArma(rifle);
        inv.agregarArma(escopeta);

        inv.mostrarArmas();
    }
}