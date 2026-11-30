/**
 *
 * @author magal
 */

package ejercicio2;

/**
 * Clase ABSTRACTA: representa una figura "en general".
 * No se puede instanciar (new Figura(...) da error), solo sirve de base
 * para las figuras concretas.
 */
public abstract class Figura {

    protected String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    // Método ABSTRACTO: no tiene cuerpo. Cada subclase está OBLIGADA a implementarlo,
    // porque cada figura calcula su área de manera distinta.
    public abstract double calcularArea();

    // Método concreto que usa el abstracto: funciona para cualquier figura
    public void mostrarArea() {
        System.out.printf("%s -> área: %.2f%n", nombre, calcularArea());
    }
}
