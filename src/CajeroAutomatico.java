import java.util.Scanner;

public class CajeroAutomatico {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double saldo = 0;  // Saldo inicial
        int opcion;

        System.out.println("BIENVENIDO AL CAJERO AUTOMÁTICO");
        System.out.println("================================");

        do {
            // Mostrar menú
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Depositar dinero");
            System.out.println("4. Salir");
            System.out.print("Elige una opción (1-4): ");

            opcion = entrada.nextInt();

            if (opcion == 1) {
                // Consultar saldo
                System.out.println("\nTu saldo actual es: $" + saldo);

            } else if (opcion == 2) {
                // Retirar dinero
                System.out.print("\n¿Cuánto quieres retirar? $");
                double retiro = entrada.nextDouble();

                if (retiro > saldo) {
                    System.out.println("No tienes suficiente dinero :(");
                } else if (retiro <= 0) {
                    System.out.println("Cantidad no válida!");
                } else {
                    saldo = saldo - retiro;
                    System.out.println("Retiraste: $" + retiro);
                    System.out.println("Tu nuevo saldo es: $" + saldo);
                }

            } else if (opcion == 3) {
                // Depositar dinero
                System.out.print("\n¿Cuánto quieres depositar? $");
                double deposito = entrada.nextDouble();

                if (deposito <= 0) {
                    System.out.println("Cantidad no válida!");
                } else {
                    saldo = saldo + deposito;
                    System.out.println("Depositaste: $" + deposito);
                    System.out.println("Tu nuevo saldo es: $" + saldo);
                }

            } else if (opcion == 4) {
                // Salir
                System.out.println("\nGracias por usar el cajero. ¡Hasta luego!");

            } else {
                System.out.println("\nOpción incorrecta! Elige del 1 al 4");
            }

        } while (opcion != 4);  // Repetir hasta que elija salir

        entrada.close();
    }
}