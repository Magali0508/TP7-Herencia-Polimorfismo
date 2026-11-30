/**
 *
 * @author magal
 */

package ejercicio3;

/**
 * Clase ABSTRACTA Empleado.
 * Todos los empleados tienen nombre y un sueldo, pero cada tipo
 * de empleado lo calcula a su manera.
 */
public abstract class Empleado {

    protected String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    // Método abstracto: cada subclase define su propio cálculo
    public abstract double calcularSueldo();
}
