package ejercicio_vehiculos;

public class PruebaVehiculo {
    public static void main(String[] args) {
        // 1. Creamos una instancia de tu clase Vehiculo
        Vehiculo miCarro = new Vehiculo("Toyota");

        // 2. Intentamos acelerar (debería decir que está apagado)
        miCarro.acelerar();

        // 3. Lo encendemos
        miCarro.encender();

        // 4. Ahora sí aceleramos y luego frenamos
        miCarro.acelerar();
        miCarro.frenar();
    }
}
