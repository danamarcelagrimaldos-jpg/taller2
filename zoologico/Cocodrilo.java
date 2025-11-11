public class Cocodrilo extends Mamifero {
    private int fuerza;

    public Cocodrilo(String nombre, int edad, int patas, String tipoEscamas, int fuerza) {
        super(nombre, edad, patas, tipoEscamas);
        this.fuerza = fuerza;
    }

    public void atacar() {
        System.out.println(nombre + " está atacando con una fuerza de " + fuerza + ".");
    }

    public void sumergirse() {
        System.out.println(nombre + " se está sumergiendo en el agua.");
    }
}
