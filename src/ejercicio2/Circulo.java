/**
 *
 * @author magal
 */

package ejercicio2;

/**
 * Circulo ES UNA Figura.
 */
public class Circulo extends Figura {

    private double radio;

    public Circulo(double radio) {
        super("Círculo");
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }

    // Implementación del método abstracto: área = pi * r²
    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
}
