

public class Estudiante extends UsuarioZoologico {

    public String horarioClases;
    public String grupo;
 
    public Estudiante(String nombre, int id, String password, String horarioClase, String grupo) {
        super(nombre,id,password);
        this.horarioClases=horarioClase;
        this.grupo = grupo;
    }
    public void subirTrabajos() {
        System.out.println("Subiendo trabajos...");
    }
    public void actualizarInformacion() {
        System.out.println("Actualizacion informacion del estudiante...");
    }

    
}
