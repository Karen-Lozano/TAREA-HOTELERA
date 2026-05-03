public class HabitacionSimple extends Habitacion {

    private boolean desayunoIncluido;
    private double costoServicioBasico;

    public HabitacionSimple(int codigo, int numeroNoches){
        super(codigo, "Simple", 35, numeroNoches, true);
    }

    @Override
    public double calcularHospedaje(){
        double subtotal = getTarifaBase() * getNumeroNoches();

        System.out.println("----- DETALLE SIMPLE -----");
        System.out.println("Tarifa por noche: " + getTarifaBase());
        System.out.println("Noches: " + getNumeroNoches());
        System.out.println("Subtotal: " + subtotal);

        return subtotal;
    }

    @Override
    public String mostrarDetalle(){
        return "Habitación Simple";
    }
}