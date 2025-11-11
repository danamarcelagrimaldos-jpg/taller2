public class UsuarioZoologico {
    protected String nombre;
    protected int ID;
    protected String contrasena;

    public UsuarioZoologico(String nombre, int ID, String contrasena) {
        this.nombre = nombre;
        this.ID = ID;
        this.contrasena = contrasena;
    }

    public void iniciarSesion() {
        System.out.println(nombre + " ha iniciado sesión.");
    }

    public void actualizarDatos() {
        System.out.println(nombre + " ha actualizado sus datos.");
    }
}
