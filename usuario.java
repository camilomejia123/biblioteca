public class usuario {
    String nombre;
    Integer id;
    String lista_prestamos;

    public usuario(String nombre, Integer id, String lista_prestamos) {
        this.nombre = nombre;
        this.id = id;
        this.lista_prestamos = lista_prestamos;
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("ID: " + id);
        System.out.println("Lista de préstamos: " + lista_prestamos);
    }

    public void agregarPrestamo(String libro) {
        lista_prestamos += libro + "\n";
        if (lista_prestamos.split("\n").length >= 3) {
            System.out.println("Límite de préstamos alcanzado. No se puede agregar más libros.");
            return;
            
        } else {
            System.out.println("Libro '" + libro + "' agregado a la lista de préstamos de " + nombre);
        }
    }

    public void devolverPrestamo(String libro) {
        if (lista_prestamos.contains(libro)) {
            lista_prestamos = lista_prestamos.replace(libro + "\n", "");
            System.out.println("Libro '" + libro + "' devuelto por " + nombre);
        } else {
            System.out.println("El libro '" + libro + "' no está en la lista de préstamos de " + nombre);
        }
    }
}
