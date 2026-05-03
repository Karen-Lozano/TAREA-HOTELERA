import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre del huésped: ");
        String nombre = sc.nextLine();

        System.out.print("Código de habitación: ");
        int codigo = sc.nextInt();

        System.out.print("Número de noches: ");
        int noches = sc.nextInt();

        System.out.print("Tipo (1.Simple 2.Suite 3.Familiar): ");
        int tipo = sc.nextInt();

        System.out.print("Cliente frecuente (true/false): ");
        boolean frecuente = sc.nextBoolean();

        Habitacion hab = null;

        if (tipo == 1) {
            hab = new HabitacionSimple(codigo, noches);
        } else if (tipo == 2) {
            hab = new Suite(codigo, noches);
        } else if (tipo == 3) {
            hab = new HabitacionFamiliar(codigo, noches);
        }

        double subtotal = hab.calcularHospedaje();

        double descuentoCliente = 0;
        if (frecuente) {
            descuentoCliente = subtotal * 0.05;
        }

        double totalFinal = subtotal - descuentoCliente;

        System.out.println("\n===== FACTURA FINAL =====");
        System.out.println("Cliente: " + nombre);
        System.out.println("Habitación: " + hab.mostrarDetalle());
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Descuento cliente frecuente: " + descuentoCliente);
        System.out.println("TOTAL A PAGAR: " + totalFinal);
    }
}