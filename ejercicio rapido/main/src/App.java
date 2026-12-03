import java.util.Scanner;
import biblioteca.biblioteca;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre del cliente: ");
        String nombre = sc.nextLine();

        System.out.print("Cantidad de entradas: ");
        int entradas = sc.nextInt();

        System.out.print("Precio de cada entrada: ");
        double precio = sc.nextDouble();

        double subtotal = biblioteca.calcularSubtotal(entradas, precio);
        double descuento = biblioteca.calcularDescuento(subtotal, entradas);
        double total = subtotal - descuento;
        int puntos = biblioteca.calcularPuntos(total);

        System.out.println();
        biblioteca.mostrarTicket(nombre, subtotal, descuento, total, puntos);

        sc.close();
    }
}
