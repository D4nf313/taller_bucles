import java.util.Scanner;

public class TablaMultiplicar {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero;

        System.out.println("TABLA DE MULTIPLICAR");
        System.out.println("====================");

        // Pedir número hasta que sea válido
        do {
            System.out.print("Dame un número del 1 al 10: ");
            numero = entrada.nextInt();

            if (numero < 1 || numero > 10) {
                System.out.println("Número incorrecto! Tiene que ser del 1 al 10");
                System.out.println("Intenta otra vez...");
            }

        } while (numero < 1 || numero > 10);

        System.out.println("\nTabla del " + numero + ":");
        System.out.println("----------------");


        int contador = 1;
        while (contador <= 10) {
            int resultado = numero * contador;
            System.out.println(numero + " x " + contador + " = " + resultado);
            contador++;
        }

        entrada.close();
    }
}