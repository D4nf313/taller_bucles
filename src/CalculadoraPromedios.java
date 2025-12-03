import java.util.Scanner;

public class CalculadoraPromedios {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("CALCULADORA DE PROMEDIOS");
        System.out.println("========================");

        System.out.print("¿Cuántas calificaciones vas a ingresar? ");
        int cantidadNotas = entrada.nextInt();

        double suma = 0;

        for (int i = 1; i <= cantidadNotas; i++) {
            System.out.print("Nota " + i + ": ");
            double nota = entrada.nextDouble();
            suma = suma + nota;
        }

        double promedio = suma / cantidadNotas;

        System.out.println("\n=== RESULTADO ===");
        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + promedio);

        // Verificar resultado
        if (promedio < 6) {
            System.out.println("Estado: REPROBADO");
        } else if (promedio >= 6 && promedio < 8) {
            System.out.println("Estado: APROBADO");
        } else {
            System.out.println("Estado: ¡EXCELENTE!");
        }

        entrada.close();
    }
}