public class Reptil extends Animal {
    protected String tipoEscamas;


    public Reptil(String nombre, int edad, int patas, String tipoEscamas) {
        super(nombre, edad, patas);
        this.tipoEscamas = tipoEscamas;
    }

    
    public void ponerHuevos() {
        System.out.println(nombre + " está poniendo huevos.");
    }

    public void cambiarPiel() {
        System.out.println(nombre + " está mudando de piel.");
    }
}
