public class MainDependencia {
    public static void main(String[] args) {
        JugadorDependencia jugador = new JugadorDependencia("Helen");
        Objeto botiquin = new Objeto("Botiquín");

        jugador.usarObjeto(botiquin);
    }
}