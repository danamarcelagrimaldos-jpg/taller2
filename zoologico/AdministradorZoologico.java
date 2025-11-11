import java.util.ArrayList;

public class AdministradorZoologico extends UsuarioZoologico {
    private String jornadaLaboral;
    private ArrayList<Animal> animales;

    public AdministradorZoologico(String nombre, int ID, String contrasena, String jornadaLaboral) {
        super(nombre, ID, contrasena);
        this.jornadaLaboral = jornadaLaboral;
        this.animales = new ArrayList<>();
    }

    public void agregarAnimal(Animal a) {
        animales.add(a);
        System.out.println("Se ha agregado " + a.nombre + " al zoológico.");
    }

    public void borrarAnimal(String nombre) {
        animales.removeIf(a -> a.nombre.equals(nombre));
        System.out.println("Se ha eliminado el animal: " + nombre);
    }

    public void verListaAnimales() {
        System.out.println("Lista de animales:");
        for (Animal a : animales) {
            System.out.println("- " + a.nombre);
        }
    }
}
