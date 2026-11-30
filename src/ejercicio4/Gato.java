/**
 *
 * @author magal
 */

package ejercicio4;

public class Gato extends Animal {

    public Gato(String nombre) {
        super(nombre, "un gato");
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: ¡Miau!");
    }
}
