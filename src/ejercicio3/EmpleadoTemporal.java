/**
 *
 * @author magal
 */

package ejercicio3;

/**
 * Empleado temporal (contratado por horas).
 * Sueldo = horas trabajadas * valor de la hora.
 */
public class EmpleadoTemporal extends Empleado {

    private int horasTrabajadas;
    private double valorHora;

    public EmpleadoTemporal(String nombre, int horasTrabajadas, double valorHora) {
        super(nombre);
        this.horasTrabajadas = horasTrabajadas;
        this.valorHora = valorHora;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public double getValorHora() {
        return valorHora;
    }

    @Override
    public double calcularSueldo() {
        return horasTrabajadas * valorHora;
    }
}
