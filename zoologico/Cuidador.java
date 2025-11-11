public class Cuidador extends UsuarioZoologico {
    private String horarioTurno;

    public Cuidador(String nombre, int ID, String contrasena, String horarioTurno) {
        super(nombre, ID, contrasena);
        this.horarioTurno = horarioTurno;
    }

    public void alimentarAnimal(Animal a) {
        System.out.println( " alimenta a " );
        a.alimentarse();
    }

    public void verListaAnimales() {
        System.out.println( " está revisando la lista de animales.");
    }
    
}
