/**
 *
 * @author magal
 */

package ejercicio1;

/**
 * Clase base (superclase) de la jerarquía de vehículos.
 * Sus atributos son PROTECTED: las subclases (como Auto) pueden usarlos
 * directamente, pero desde otras clases de otros paquetes no se ven.
 */
public class Vehiculo {

    protected String marca;
    protected String modelo;

    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void mostrarInfo() {
        System.out.println("Vehículo: " + marca + " " + modelo);
    }
}
