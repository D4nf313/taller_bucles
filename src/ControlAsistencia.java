import java.util.Scanner;

public class ControlAsistencia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== REGISTRO DE ASISTENCIA ===");

        System.out.print("Número de estudiantes: ");
        int numEstudiantes = sc.nextInt();
        sc.nextLine(); // Limpiar

        int i = 1;
        String presentes = "";
        String ausentes = "";

        while (i <= numEstudiantes) {
            System.out.println("\nEstudiante " + i + ":");
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("¿Vino hoy? (si/no): ");
            String vino = sc.nextLine();

            if (vino.equalsIgnoreCase("si")) {
                presentes += nombre + "\n";
                System.out.println("✓ Presente");
            } else {
                ausentes += nombre + "\n";
                System.out.println("✗ Ausente");
            }

            i++;
        }

        // Mostrar resultados
        System.out.println("\n----- LISTA FINAL -----");
        System.out.println("\nPRESENTES:");
        System.out.println(presentes);

        System.out.println("AUSENTES:");
        System.out.println(ausentes);

        sc.close();
    }
}
