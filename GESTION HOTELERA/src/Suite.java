public class Suite extends Habitacion {

    private boolean jacuzzi;
    private boolean servicioPremium;

    public Suite(int codigo, int numeroNoches){
        super(codigo, "Suite", 80, numeroNoches, true);
    }

    @Override
    public double calcularHospedaje(){
        double subtotal = getTarifaBase() * getNumeroNoches();
        double recargo = 50;

        double total = subtotal + recargo;

        System.out.println("----- DETALLE SUITE -----");
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Recargo premium: " + recargo);
        System.out.println("Total: " + total);

        return total;
    }

    @Override
    public String mostrarDetalle(){
        return "Suite";
    }
}