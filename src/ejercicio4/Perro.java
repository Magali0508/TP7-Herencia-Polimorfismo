/**
 *
 * @author magal
 */

package ejercicio4;

public class Perro extends Animal {

    public Perro(String nombre) {
        super(nombre, "un perro");
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: ¡Guau guau!");
    }
}
