public class libro {
    String titulo;
    String autor;
    Integer codigo;
    Boolean disponible;

    public libro(String titulo, String autor, Integer codigo, Boolean disponible) {
        this.titulo = titulo;
        this.autor = autor;
        this.codigo = codigo;
        this.disponible = disponible;
    }

    public void mostrarDatos() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Código: " + codigo);
        System.out.println("Disponible: " + (disponible ? "Sí" : "No"));
    }

    public void marcarComoPrestado() {
        if (disponible) {
            disponible = false;
            System.out.println("El libro '" + titulo + "' ha sido marcado como prestado.");
        }
    }
    public void marcarComoDisponible() {
        disponible = true;
        System.out.println("El libro '" + titulo + "' ha sido marcado como disponible.");
    }
}
