import java.util.Scanner;

public class menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] libros = {};
        String usuarios = "";
        String prestamos = "";

        biblioteca miBiblioteca = new biblioteca(libros, usuarios, prestamos);

        int opcion = -1;
        do {
            System.out.println("\n Menú Biblioteca ");
            System.out.println("1. Registrar libro");
            System.out.println("2. Registrar usuario");
            System.out.println("3. Prestar libro");
            System.out.println("4. Devolver libro");
            System.out.println("5. Mostrar libros disponibles");
            System.out.println("6. Mostrar usuarios registrados");
            System.out.println("7. Mostrar historial de préstamos");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            if (!sc.hasNextLine()) {
                System.out.println(" Entrada cerrada. Terminando el programa.");
                break;
            }

            String input = sc.nextLine();

            if (input.matches("\\d+")) {
                opcion = Integer.parseInt(input);
            } else {
                System.out.println(" Entrada no válida. Por favor, ingresa un número.");
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.println(miBiblioteca.registrar_libro());
                    break;
                case 2:
                    System.out.println(miBiblioteca.registrar_usuario());
                    break;
                case 3:
                    System.out.println(miBiblioteca.prestar_libro());
                    break;
                case 4:
                    System.out.println(miBiblioteca.devolverLibro());
                    break;
                case 5:
                    miBiblioteca.mostrarLibrosDisponibles();
                    break;
                case 6:
                    miBiblioteca.mostrarUsuarios();
                    break;
                case 7:
                    miBiblioteca.mostrarHistorialPrestamos();
                    break;
                case 0:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
