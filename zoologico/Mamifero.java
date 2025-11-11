public class Mamifero extends Animal {
    protected String tipoDePiel;

    // Constructor
    public Mamifero(String nombre, int edad, int patas, String tipoDePiel) {
        super(nombre, edad, patas);
        this.tipoDePiel = tipoDePiel;
    }

    // Métodos específicos
    public void amamantar() {
        System.out.println(nombre + " está amamantando a sus crías.");
    }

    public void reproducirse() {
        System.out.println(nombre + " se está reproduciendo de forma vivípara.");
    }
}
