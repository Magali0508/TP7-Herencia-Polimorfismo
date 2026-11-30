/**
 *
 * @author magal
 */

package ejercicio1;

/**
 * Auto ES UN Vehiculo (herencia con extends).
 * Hereda marca y modelo, y agrega su propio atributo: cantidadPuertas.
 */
public class Auto extends Vehiculo {

    private int cantidadPuertas;

    public Auto(String marca, String modelo, int cantidadPuertas) {
        // super(...) llama al constructor de Vehiculo para inicializar marca y modelo.
        // Tiene que ser la PRIMERA línea del constructor.
        super(marca, modelo);
        this.cantidadPuertas = cantidadPuertas;
    }

    public int getCantidadPuertas() {
        return cantidadPuertas;
    }

    // Sobrescribimos el método heredado para mostrar también las puertas
    @Override
    public void mostrarInfo() {
        // marca y modelo son protected en Vehiculo, por eso Auto puede usarlos directamente
        System.out.println("Auto: " + marca + " " + modelo + " | Puertas: " + cantidadPuertas);
    }
}
