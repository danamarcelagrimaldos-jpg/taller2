public class Elefante extends Mamifero {

    public Elefante(String nombre, int edad, int patas, String tipoDePiel) {
        super(nombre, edad, patas, tipoDePiel);
    }

    public void usarTrompa() {
        System.out.println( " está usando su trompa.");
    }

    public void empujarTroncos() {
        System.out.println( " está empujando troncos.");
    }
}
