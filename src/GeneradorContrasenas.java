import java.util.Random;
import java.util.Scanner;

public class GeneradorContrasenas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Random random = new Random();

        System.out.println("GENERADOR DE CONTRASEÑAS");
        System.out.println("========================");

        System.out.print("¿Cuántos caracteres quieres? ");
        int longitud = entrada.nextInt();

        // Caracteres que se pueden usar
        String letras = "abcdefghijklmnopqrstuvwxyz";
        String numeros = "0123456789";
        String especiales = "!@#$%&";

        String contrasena = "";

        // Generar cada carácter de la contraseña
        for (int i = 0; i < longitud; i++) {
            // Elegir qué tipo de carácter usar (1, 2 o 3)
            int tipo = random.nextInt(3) + 1;

            if (tipo == 1) {
                // Letra minúscula
                int pos = random.nextInt(letras.length());
                contrasena += letras.charAt(pos);
            } else if (tipo == 2) {
                // Número
                int pos = random.nextInt(numeros.length());
                contrasena += numeros.charAt(pos);
            } else {
                // Carácter especial
                int pos = random.nextInt(especiales.length());
                contrasena += especiales.charAt(pos);
            }
        }

        System.out.println("\nTu contraseña nueva es:");
        System.out.println("=======================");
        System.out.println(contrasena);

        entrada.close();
    }
}