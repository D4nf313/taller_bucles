import java.util.Scanner;

public class CajaRegistradoraComidaRapida {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int total = 0;
        int eleccion;

        System.out.println("CAJA DE COMIDA RAPIDA");
        System.out.println("---------------------");

        // Bucle para agregar productos
        do {
            System.out.println("\nQue quieres comprar?");
            System.out.println("1. Hamburguesa ($50)");
            System.out.println("2. Papas ($30)");
            System.out.println("3. Refresco ($20)");
            System.out.println("4. YA NO QUIERO MAS");
            System.out.print("Dime el numero: ");

            eleccion = sc.nextInt();

            switch(eleccion) {
                case 1:
                    total += 50;
                    break;
                case 2:
                    total += 30;
                    break;
                case 3:
                    total += 20;
                    break;
                case 4:
                    System.out.println("Terminando pedido...");
                    break;
                default:
                    System.out.println("Numero equivocado!");
            }

            if (eleccion != 4) {
                System.out.println("Total: $" + total);
            }

        } while(eleccion != 4);

        // Mostrar resultado
        if (total > 0) {
            System.out.println("\nRESULTADO FINAL:");
            System.out.println("Debes pagar: $" + total);

            System.out.print("Cuanto das? $");
            int dinero = sc.nextInt();

            if (dinero >= total) {
                int cambio = dinero - total;
                System.out.println("Tu cambio: $" + cambio);
                System.out.println("¡GRACIAS!");
            } else {
                System.out.println("Te falta dinero :(");
            }
        }

        sc.close();
    }


}
