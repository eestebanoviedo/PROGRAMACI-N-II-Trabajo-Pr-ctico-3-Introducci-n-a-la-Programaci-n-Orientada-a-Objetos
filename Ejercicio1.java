class Estudiante {
    String nombre;
    String apellido;
    String curso;
    double calificacion;

    void mostrarInfo() {
        System.out.println("Estudiante: " + nombre + " " + apellido);
        System.out.println("Curso: " + curso);
        System.out.println("Calificación: " + calificacion);
    }

    void subirCalificacion(double puntos) {
        calificacion += puntos;
    }

    void bajarCalificacion(double puntos) {
        calificacion -= puntos;
    }
}

public class Ejercicio1 {
    public static void main(String[] args) {
        Estudiante e1 = new Estudiante();
        e1.nombre = "Lucía";
        e1.apellido = "Gómez";
        e1.curso = "Programación II";
        e1.calificacion = 7;

        System.out.println("--- Antes de cambios ---");
        e1.mostrarInfo();

        e1.subirCalificacion(2);   
        e1.bajarCalificacion(1);   

        System.out.println("--- Después de cambios ---");
        e1.mostrarInfo();
    }
}
