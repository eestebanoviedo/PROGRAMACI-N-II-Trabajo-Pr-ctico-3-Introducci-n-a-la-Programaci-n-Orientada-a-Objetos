class Mascota {
    String nombre;
    String especie;
    int edad;

    void mostrarInfo() {
        System.out.println("Mascota: " + nombre +
                           " | Especie: " + especie +
                           " | Edad: " + edad);
    }

    void cumplirAnios() {
        edad++;
    }
}

public class Ejercicio2 {
    public static void main(String[] args) {
        Mascota m1 = new Mascota();
        m1.nombre = "Toby";
        m1.especie = "Perro";
        m1.edad = 3;

        System.out.println("--- Estado inicial ---");
        m1.mostrarInfo();

        m1.cumplirAnios();
        m1.cumplirAnios();

        System.out.println("--- Después de dos años ---");
        m1.mostrarInfo();
    }
}
