public class HabitacionFamiliar extends Habitacion {

    private int capacidadPersonas;
    private double descuentoFamiliar;

    public HabitacionFamiliar(int codigo, int numeroNoches){
        super(codigo, "Familiar", 60, numeroNoches, true);
    }

    @Override
    public double calcularHospedaje(){
        double subtotal = getTarifaBase() * getNumeroNoches();
        double descuento = 0;

        if (getNumeroNoches() > 5) {
            descuento = subtotal * 0.10;
        }

        double total = subtotal - descuento;

        System.out.println("----- DETALLE FAMILIAR -----");
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Descuento: " + descuento);
        System.out.println("Total: " + total);

        return total;
    }

    @Override
    public String mostrarDetalle(){
        return "Habitación Familiar";
    }
}
