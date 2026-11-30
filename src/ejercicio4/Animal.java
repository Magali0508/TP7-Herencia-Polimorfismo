/**
 *
 * @author magal
 */

package ejercicio4;

/**
 * Clase base Animal (no es abstracta: la consigna la pide como clase común).
 * Define un comportamiento general que las subclases pueden sobrescribir.
 */
public class Animal {

    protected String nombre;
    protected String especie;

    public Animal(String nombre, String especie) {
        this.nombre = nombre;
        this.especie = especie;
    }

    public String getNombre() {
        return nombre;
    }

    // Comportamiento genérico: cada subclase lo reemplaza con @Override
    public void hacerSonido() {
        System.out.println(nombre + " hace un sonido.");
    }

    // Este método NO se sobrescribe: todas las subclases usan esta versión heredada
    public void describirAnimal() {
        System.out.println("Soy " + nombre + " y soy " + especie + ".");
    }
}
