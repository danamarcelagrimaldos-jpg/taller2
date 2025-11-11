public class Iguana extends Reptil {
    private String color;

    public Iguana(String nombre, int edad, int patas, String tipoEscamas, String color) {
        super(nombre, edad, patas, tipoEscamas);
        this.color = color;
    }

    public void camuflarse() {
        System.out.println("se camufla con su entorno. Su color actual es " + color + ".");
    }

    public void tomarSol() {
        System.out.println( "está tomando el sol para calentarse.");
    }
}
