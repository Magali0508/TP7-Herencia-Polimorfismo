# TP7 · Herencia y Polimorfismo en Java

**Materia:** Programación II, Tecnicatura Universitaria en Programación a Distancia (UTN)
**Alumna:** Magalí Tron

## Estructura del proyecto

```
src/
├── tp7/
│   └── Main.java              ← clase principal: ejecuta los 4 ejercicios
├── ejercicio1/                ← Vehículos y herencia básica
│   ├── Vehiculo.java
│   └── Auto.java
├── ejercicio2/                ← Figuras geométricas y métodos abstractos
│   ├── Figura.java            (abstracta)
│   ├── Circulo.java
│   └── Rectangulo.java
├── ejercicio3/                ← Empleados y polimorfismo
│   ├── Empleado.java          (abstracta)
│   ├── EmpleadoPlanta.java
│   └── EmpleadoTemporal.java
└── ejercicio4/                ← Animales y comportamiento sobrescrito
    ├── Animal.java
    ├── Perro.java
    ├── Gato.java
    └── Vaca.java
```

## Requisitos

- JDK 17 o superior.

## Cómo ejecutar

La clase `tp7.Main` ejecuta las 4 demos una detrás de otra:

| Demo | Método en `Main` | Qué muestra |
|------|------------------|-------------|
| 1 | `ejercicio1()` | `extends`, atributos `protected`, `super(...)` y `mostrarInfo()` sobrescrito |
| 2 | `ejercicio2()` | Clase y método abstractos; área de cada figura con polimorfismo sobre un array |
| 3 | `ejercicio3()` | `calcularSueldo()` polimórfico, `instanceof` y downcasting a `EmpleadoPlanta` |
| 4 | `ejercicio4()` | `hacerSonido()` sobrescrito con `@Override` en una lista de animales |

### Opción 1: NetBeans

1. Abrir el proyecto con **File → Open Project**.
2. En el panel *Projects*, ir a `Source Packages → tp7 → Main.java`.
3. Clic derecho sobre `Main.java` → **Run File** (Shift + F6).

### Opción 2: Línea de comandos

Desde la carpeta raíz del proyecto (la que contiene `src`):

**Compilar**
```
javac -encoding UTF-8 -d out src/tp7/*.java src/ejercicio1/*.java src/ejercicio2/*.java src/ejercicio3/*.java src/ejercicio4/*.java
```

**Ejecutar**
```
java -cp out tp7.Main
```

> La carpeta `out` se genera al compilar y no forma parte de la entrega.
