import java.util.Scanner;

public class CalculadoraDescuentos {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("CALCULADORA DE DESCUENTOS");
        System.out.println("==========================");

        System.out.print("Dime el precio del producto: $");
        double precio = entrada.nextDouble();

        System.out.println("\nPrecio original: $" + precio);
        System.out.println("==============================");

        for (int descuento = 10; descuento <= 50; descuento = descuento + 10) {
            double valorDescuento = precio * descuento / 100;

            double precioConDescuento = precio - valorDescuento;

            System.out.println("Con " + descuento + "% de descuento:");
            System.out.println("  Descuento: $" + valorDescuento);
            System.out.println("  Precio final: $" + precioConDescuento);
            System.out.println();
        }

        entrada.close();
    }
}
