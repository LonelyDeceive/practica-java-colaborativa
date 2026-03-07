package ejercicio_persona;

public class Persona {
    // 1. Definir los atributos (variables)
    private String nombre;
    private int edad;

    // 2. Crear el Constructor
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // 3. Método para saludar
    public void saludar() {
        System.out.println("Hola, mi nombre es " + nombre);
    }

    // 4. Método opcional para mostrar la edad
    public void mostrarEdad() {
        System.out.println("Tengo " + edad + " años");
    }

    // 5. Método main para probar la clase
    public static void main(String[] args) {
        Persona p = new Persona("Alejandra", 19);
        p.saludar();
        p.mostrarEdad();
    }
}