import java.util.Scanner;
import java.util.ArrayList;

public class biblioteca {
    String [] lista_libros;
    String lista_usuarios;
    String prestamos;

    public biblioteca(String[] lista_libros, String lista_usuarios, String prestamos) {
        this.lista_libros = lista_libros;
        this.lista_usuarios = lista_usuarios;
        this.prestamos = prestamos;
    }

    public String registrar_libro() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el nombre del libro:");
        String libro = sc.nextLine();
        ArrayList<String> libros = new ArrayList<>();
        for (String l : lista_libros) {
            libros.add(l);
        }
        libros.add(libro);
        lista_libros = libros.toArray(new String[0]);
        return "Libro registrado: " + libro;
    }
    public String registrar_usuario() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el nombre del usuario:");
        String usuario = sc.nextLine();
        lista_usuarios += usuario + "\n";
        return "Usuario registrado: " + usuario;
    }
    public String prestar_libro() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el nombre del libro a prestar:");
        String libro = sc.nextLine();
        System.out.println("Ingrese el nombre del usuario:");
        String usuario = sc.nextLine();

        
        String libroencontrado = null;
        for (String l : lista_libros) {
            if (l.equals(libro)) {
                libroencontrado = l;
                break;
            }
        }
        if (libroencontrado == null) {
            return "Libro no encontrado: " + libro; 
        }

        if (prestamos.contains("Libro: " + libro + ",")) {
            return "El libro ya está prestado: " + libro;
        }

        
        int contador = 0;
        String[] registros = prestamos.split("\n");
        for (String reg : registros) {
            if (reg.contains("Usuario: " + usuario + ",")) {
                contador++;
            }
        }
        if (contador >= 3) {
            return "El usuario " + usuario + " ya tiene 3 libros prestados.";
        }

        
        System.out.println("Ingrese la fecha de inicio (ejemplo: 2025-08-21):");
        String fechaInicio = sc.nextLine();
        System.out.println("Ingrese la fecha límite (ejemplo: 2025-09-01):");
        String fechaLimite = sc.nextLine();

        
        prestamos += "Libro: " + libro +  ", Usuario: " + usuario + ", Fecha inicio: " + fechaInicio + ", Fecha límite: " + fechaLimite + "\n";

        return "Libro prestado: " + libro + " a " + usuario + 
            " desde " + fechaInicio + " hasta " + fechaLimite;
    }
    public String devolverLibro() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el nombre del libro a devolver:");
        String libro = sc.nextLine();
        System.out.println("Ingrese el nombre del usuario:");
        String usuario = sc.nextLine();

        String prestamoEncontrado = null;
        String[] registros = prestamos.split("\n");
        for (String p : registros) {
            if (p.contains("Libro: " + libro + ",") && p.contains("Usuario: " + usuario + ",")) {
                prestamoEncontrado = p;
                break;
            }
        }

        if (prestamoEncontrado == null) {
            sc.close();
            return "No se encontró préstamo de ese libro para ese usuario.";
        }

        String[] datos = prestamoEncontrado.split(",");
        String fechaLimite = datos[3].replace(" Fecha límite: ", "").trim();

        System.out.println("Ingrese la fecha real de devolución (ejemplo: 2025-09-05):");
        String fechaDevolucion = sc.nextLine();

        int multa = 0;
        if (fechaDevolucion.compareTo(fechaLimite) > 0) {
            int diasRetraso = calcularDiasRetraso(fechaLimite, fechaDevolucion);
            multa = diasRetraso * 500;
        }

    
        prestamos = prestamos.replace(prestamoEncontrado + "\n", "");

        sc.close();

        if (multa > 0) {
            return "Libro devuelto con retraso. Multa: $" + multa;
        } else {
            return "Libro devuelto a tiempo. Sin multa.";
        }
    }

    public int calcularDiasRetraso(String fechaLimite, String fechaDevolucion) {
        java.time.LocalDate fLimite = java.time.LocalDate.parse(fechaLimite);
        java.time.LocalDate fDevolucion = java.time.LocalDate.parse(fechaDevolucion);
        return (int) java.time.temporal.ChronoUnit.DAYS.between(fLimite, fDevolucion);
    }
    public void mostrarLibrosDisponibles() {
        System.out.println("\n Libros disponibles:");
        for (String libro : lista_libros) { 
            System.out.println("- " + libro);
        }
    }

    public void mostrarUsuarios() {
        System.out.println("\n Usuarios registrados:");
        String[] usuarios = lista_usuarios.split("\n"); 
        for (String usuario : usuarios) {
            if (!usuario.trim().isEmpty()) {
                System.out.println("- " + usuario);
            }
        }
    }

    public void mostrarHistorialPrestamos() {
        System.out.println("\n Historial de préstamos:");
        System.out.println(prestamos.isEmpty() ? "No hay préstamos registrados." : prestamos);
    }
}