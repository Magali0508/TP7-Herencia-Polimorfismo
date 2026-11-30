/**
 *
 * @author magal
 */

package ejercicio2;

/**
 * Rectangulo ES UNA Figura.
 */
public class Rectangulo extends Figura {

    private double base;
    private double altura;

    public Rectangulo(double base, double altura) {
        super("Rectángulo");
        this.base = base;
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }

    // Implementación del método abstracto: área = base * altura
    @Override
    public double calcularArea() {
        return base * altura;
    }
}
