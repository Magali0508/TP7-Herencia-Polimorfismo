/**
 *
 * @author magal
 */

package ejercicio4;

public class Vaca extends Animal {

    public Vaca(String nombre) {
        super(nombre, "una vaca");
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: ¡Muuu!");
    }
}
