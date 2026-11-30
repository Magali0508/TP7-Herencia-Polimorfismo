/**
 *
 * @author magal
 */

package tp7;

import ejercicio1.Auto;
import ejercicio1.Vehiculo;
import ejercicio2.Circulo;
import ejercicio2.Figura;
import ejercicio2.Rectangulo;
import ejercicio3.Empleado;
import ejercicio3.EmpleadoPlanta;
import ejercicio3.EmpleadoTemporal;
import ejercicio4.Animal;
import ejercicio4.Gato;
import ejercicio4.Perro;
import ejercicio4.Vaca;

import java.util.ArrayList;
import java.util.List;

/**
 * TP7 · Herencia y Polimorfismo
 * Clase Main que ejecuta los cuatro ejercicios.
 */
public class Main {

    public static void main(String[] args) {
        ejercicio1();
        ejercicio2();
        ejercicio3();
        ejercicio4();
    }

    // =====================================================================
    // Ejercicio 1 · Vehículos y herencia básica
    // =====================================================================
    private static void ejercicio1() {
        System.out.println("===== Ejercicio 1 · Vehículos =====");

        Auto auto = new Auto("Toyota", "Corolla", 4);
        auto.mostrarInfo();   // ejecuta la versión sobrescrita en Auto

        // Para comparar: un Vehiculo común usa la versión original del método
        Vehiculo vehiculo = new Vehiculo("Honda", "CB 190");
        vehiculo.mostrarInfo();
        System.out.println();
    }

    // =====================================================================
    // Ejercicio 2 · Figuras geométricas y métodos abstractos
    // =====================================================================
    private static void ejercicio2() {
        System.out.println("===== Ejercicio 2 · Figuras =====");

        // Array de tipo Figura (la clase abstracta) que guarda círculos y rectángulos.
        // Esto es UPCASTING: un Circulo se guarda como Figura.
        Figura[] figuras = {
            new Circulo(3),
            new Rectangulo(4, 5),
            new Circulo(1.5),
            new Rectangulo(2.5, 2.5)
        };

        // Polimorfismo: el mismo llamado calcularArea() ejecuta
        // la versión de Circulo o la de Rectangulo según el objeto real.
        for (Figura f : figuras) {
            f.mostrarArea();
        }
        System.out.println();
    }

    // =====================================================================
    // Ejercicio 3 · Empleados y polimorfismo
    // =====================================================================
    private static void ejercicio3() {
        System.out.println("===== Ejercicio 3 · Empleados =====");

        // Lista de tipo Empleado con objetos de las dos subclases (upcasting)
        List<Empleado> empleados = new ArrayList<>();
        empleados.add(new EmpleadoPlanta("Laura Díaz", 800000, 5));
        empleados.add(new EmpleadoTemporal("Pedro Sosa", 120, 4500));
        empleados.add(new EmpleadoPlanta("Carlos Ruiz", 950000, 12));
        empleados.add(new EmpleadoTemporal("Ana Gómez", 80, 5000));

        // 1) calcularSueldo() polimórfico
        System.out.println("-- Sueldos --");
        for (Empleado e : empleados) {
            System.out.printf("%s: $%.2f%n", e.getNombre(), e.calcularSueldo());
        }

        // 2) instanceof para clasificar + downcasting seguro
        System.out.println("-- Clasificación --");
        int cantPlanta = 0;
        int cantTemporal = 0;
        for (Empleado e : empleados) {
            if (e instanceof EmpleadoPlanta) {
                // Ya verificamos que es EmpleadoPlanta, así que el cast es seguro.
                EmpleadoPlanta planta = (EmpleadoPlanta) e;   // DOWNCASTING
                // getAntiguedad() solo existe en EmpleadoPlanta:
                // con la variable "e" (tipo Empleado) no se podría llamar.
                System.out.println(planta.getNombre() + " es de PLANTA, antigüedad: "
                        + planta.getAntiguedad() + " años");
                cantPlanta++;
            } else if (e instanceof EmpleadoTemporal) {
                System.out.println(e.getNombre() + " es TEMPORAL");
                cantTemporal++;
            }
        }
        System.out.println("Total de planta: " + cantPlanta + " | Total temporales: " + cantTemporal);
        System.out.println();
    }

    // =====================================================================
    // Ejercicio 4 · Animales y comportamiento sobrescrito
    // =====================================================================
    private static void ejercicio4() {
        System.out.println("===== Ejercicio 4 · Animales =====");

        List<Animal> animales = new ArrayList<>();
        animales.add(new Perro("Firulais"));
        animales.add(new Gato("Michi"));
        animales.add(new Vaca("Lola"));

        // Polimorfismo: cada animal ejecuta SU versión de hacerSonido()
        for (Animal a : animales) {
            a.describirAnimal();   // método heredado, igual para todos
            a.hacerSonido();       // método sobrescrito, distinto en cada uno
        }
    }
}
