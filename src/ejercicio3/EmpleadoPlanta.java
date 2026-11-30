/**
 *
 * @author magal
 */

package ejercicio3;

/**
 * Empleado de planta permanente.
 * Sueldo = sueldo básico + 2% del básico por cada año de antigüedad.
 */
public class EmpleadoPlanta extends Empleado {

    private double sueldoBasico;
    private int antiguedad;   // en años

    public EmpleadoPlanta(String nombre, double sueldoBasico, int antiguedad) {
        super(nombre);
        this.sueldoBasico = sueldoBasico;
        this.antiguedad = antiguedad;
    }

    // Método PROPIO de EmpleadoPlanta: no existe en Empleado ni en EmpleadoTemporal.
    // Para llamarlo desde una variable de tipo Empleado hace falta DOWNCASTING.
    public int getAntiguedad() {
        return antiguedad;
    }

    public double getSueldoBasico() {
        return sueldoBasico;
    }

    @Override
    public double calcularSueldo() {
        double adicionalAntiguedad = sueldoBasico * 0.02 * antiguedad;
        return sueldoBasico + adicionalAntiguedad;
    }
}
