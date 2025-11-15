class Libro {
    private String titulo;
    private String autor;
    private int anioPublicacion;

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        if (anioPublicacion > 0 && anioPublicacion <= 2025) {
            this.anioPublicacion = anioPublicacion;
        } else {
            System.out.println("Año de publicación inválido: " + anioPublicacion);
        }
    }

    public void mostrarInfo() {
        System.out.println("Libro: " + titulo +
                           " | Autor: " + autor +
                           " | Año: " + anioPublicacion);
    }
}

public class Ejercicio3 {
    public static void main(String[] args) {
        Libro libro = new Libro();

        libro.setTitulo("1984");
        libro.setAutor("George Orwell");

        // Intento inválido
        libro.setAnioPublicacion(-10);

        // Intento válido
        libro.setAnioPublicacion(1949);

        System.out.println("--- Información final del libro ---");
        libro.mostrarInfo();
    }
}
