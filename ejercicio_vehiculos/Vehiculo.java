package ejercicio_vehiculos;

public class Vehiculo {
    private String marca;
    private boolean encendido;

    public Vehiculo(String marca) {
        this.marca = marca;
        this.encendido = false;
    }

    // Método: encender
    public void encender() {
        this.encendido = true;
        System.out.println("El vehículo está encendido.");
    }

    // Método: acelerar
    public void acelerar() {
        if (encendido) {
            System.out.println("Acelerando...");
        } else {
            System.out.println("No se puede acelerar, el vehículo está apagado.");
        }
    }

    // Método: frenar
    public void frenar() {
        System.out.println("Frenando el vehículo.");
    }
}
