class Gallina {
    int idGallina;
    int edad;
    int huevosPuestos;

    void ponerHuevo() {
        huevosPuestos++;
    }

    void envejecer() {
        edad++;
    }

    void mostrarEstado() {
        System.out.println("Gallina ID: " + idGallina +
                           " | Edad: " + edad +
                           " | Huevos puestos: " + huevosPuestos);
    }
}

public class Ejercicio4 {
    public static void main(String[] args) {
        Gallina g1 = new Gallina();
        g1.idGallina = 1;
        g1.edad = 2;
        g1.huevosPuestos = 0;

        Gallina g2 = new Gallina();
        g2.idGallina = 2;
        g2.edad = 1;
        g2.huevosPuestos = 0;

        // Simulación
        g1.envejecer();
        g1.ponerHuevo();
        g1.ponerHuevo();

        g2.envejecer();
        g2.ponerHuevo();

        System.out.println("--- Estado de las gallinas ---");
        g1.mostrarEstado();
        g2.mostrarEstado();
    }
}
