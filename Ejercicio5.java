class NaveEspacial {
    String nombre;
    int combustible;     

    void despegar() {
        if (combustible >= 10) {
            combustible -= 10;
            System.out.println(nombre + " ha despegado. Combustible: " + combustible);
        } else {
            System.out.println("No hay suficiente combustible para despegar.");
        }
    }

    void avanzar(int distancia) {
        int consumo = distancia * 2; 
        if (combustible >= consumo) {
            combustible -= consumo;
            System.out.println(nombre + " avanzó " + distancia +
                               " km. Combustible restante: " + combustible);
        } else {
            System.out.println("Combustible insuficiente para avanzar " + distancia + " km.");
        }
    }

    void recargarCombustible(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("Cantidad inválida para recargar.");
            return;
        }

        if (combustible + cantidad > 100) {
            combustible = 100;
            System.out.println("Se recargó hasta el máximo. Combustible: " + combustible);
        } else {
            combustible += cantidad;
            System.out.println("Se recargó " + cantidad +
                               " unidades. Combustible: " + combustible);
        }
    }

    void mostrarEstado() {
        System.out.println("Nave: " + nombre + " | Combustible: " + combustible);
    }
}

public class Ejercicio5 {
    public static void main(String[] args) {
        NaveEspacial nave = new NaveEspacial();
        nave.nombre = "Explorer";
        nave.combustible = 50;

        System.out.println("--- Estado inicial ---");
        nave.mostrarEstado();

        nave.avanzar(30);

        nave.recargarCombustible(40);
        nave.despegar();
        nave.avanzar(10);

        System.out.println("--- Estado final ---");
        nave.mostrarEstado();
    }
}
