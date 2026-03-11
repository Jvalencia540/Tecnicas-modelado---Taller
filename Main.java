import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<MaterialBibliografico> inventario = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n=== BIBLIOTECA - MENU PRINCIPAL ===");
            System.out.println("1. Agregar material");
            System.out.println("2. Listar materiales");
            System.out.println("3. Simular préstamo (mostrar multa)");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción (1-4): ");
            
            opcion = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcion) {
                case 1:
                    agregarMaterial();
                    break;
                case 2:
                    listarMateriales();
                    break;
                case 3:
                    simularPrestamo();
                    break;
                case 4:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
                    break;
            }
        } while (opcion != 4);
    }

    private static void agregarMaterial() {
        System.out.println("Tipo: 1.Libro, 2.Revista, 3.Pelicula");
        int tipo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Título: "); String t = scanner.nextLine();
        System.out.print("ID: "); String id = scanner.nextLine();

        try {
            if (tipo == 1) {
                System.out.print("Autor: "); String a = scanner.nextLine();
                System.out.print("Páginas: "); int p = scanner.nextInt();
                inventario.add(new Libro(t, id, a, p));
            } else if (tipo == 2) {
                System.out.print("Periodicidad: "); String per = scanner.nextLine();
                System.out.print("Edición: "); int ed = scanner.nextInt();
                inventario.add(new Revista(t, id, per, ed));
            } else if (tipo == 3) {
                System.out.print("Director: "); String dir = scanner.nextLine();
                System.out.print("Duración (min): "); int dur = scanner.nextInt();
                inventario.add(new Pelicula(t, id, dir, dur));
            }
        } catch (Exception e) {
            System.out.println("Error al agregar: " + e.getMessage());
        }
    }

    private static void listarMateriales() {
        System.out.println("\n--- Lista de Materiales ---");
        for (int i = 0; i < inventario.size(); i++) {
            System.out.print("[" + i + "] ");
            inventario.get(i).mostrarInformacion();
        }
    }

    private static void simularPrestamo() {
        listarMateriales();
        System.out.print("Ingrese el índice del material (0, 1, ...): ");
        int index = scanner.nextInt();
        System.out.print("Días de retraso: ");
        int dias = scanner.nextInt();

        if (index >= 0 && index < inventario.size()) {
            MaterialBibliografico m = inventario.get(index);
            double multa = m.calcularMulta(dias);
            System.out.printf("Material: %s | Multa total: $%.2f pesos%n", m.getTitulo(), multa);
        } else {
            System.out.println("Índice no válido.");
        }
    }
}