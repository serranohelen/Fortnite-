class JugadorDependencia {
    private String nombre;

    public JugadorDependencia(String nombre) {
        this.nombre = nombre;
    }

    public void usarObjeto(Objeto objeto) {
        System.out.println(nombre + " usa el objeto: " + objeto.getNombre() + " para curarse.");
    }
}