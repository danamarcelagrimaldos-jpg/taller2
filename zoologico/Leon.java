public class Leon extends Mamifero{
    private boolean melena;

    public Leon(String nombre, int edad, int patas, String tipoDePiel, boolean melena) {
        super(nombre, edad, patas, tipoDePiel);
        this.melena = melena;
    }

    public void rugir() {
        System.out.println( " está rugiendo con fuerza.");
    }

    public void cazar() {
        System.out.println( " está cazando su presa.");
    }
}
