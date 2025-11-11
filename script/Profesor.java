

public class Profesor extends UsuarioZoologico {
    
    public String materia;
    public String horarioClase;

    public Profesor (String nombre, int id, String password, String materia, String horarioClase) {
        super(nombre, id, password);
        this.materia = materia;
        this.horarioClase = horarioClase;
    }

    public void calificarTrabajo() {
        System.out.println("El profesor esta calificando trabajos de los estudiantes...");
    }

    public void actualizarNOtas() {
        System.out.println("El profesor esta actualizando notas en el sistema...");
    }

    public void programarClase() {
        System.out.println("El profesor esta programando clase...");
    }
}
