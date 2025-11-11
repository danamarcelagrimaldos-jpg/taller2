public class Animal {
    protected String nombre;
    protected int edad;
    protected int patas;

    
    public Animal(String nombre, int edad, int patas) {
        this.nombre = nombre;
        this.edad = edad;
        this.patas = patas;
    }

    
    public void alimentarse() {
        System.out.println(nombre + " se está alimentando.");
    }

    public void descansar() {
        System.out.println(nombre + " está descansando.");
    }

    public void desplazarse() {
        System.out.println(nombre + " se está desplazando.");
    }

  

}
