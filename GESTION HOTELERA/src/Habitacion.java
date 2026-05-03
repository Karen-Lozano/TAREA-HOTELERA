public abstract class Habitacion {

    private int codigo;
    private String tipoHabitacion;
    private double tarifaBase;
    private int numeroNoches;
    private boolean disponible;

    public Habitacion(int codigo, String tipoHabitacion, double tarifaBase, int numeroNoches, boolean disponible){
        this.codigo = codigo;
        this.tipoHabitacion = tipoHabitacion;
        this.tarifaBase = tarifaBase;
        this.numeroNoches = numeroNoches;
        this.disponible = disponible;
    }

    public abstract double calcularHospedaje();
    public abstract String mostrarDetalle();

    public boolean verificarDisponibilidad(){
        return disponible;
    }

    // GETTERS
    public double getTarifaBase() {
        return tarifaBase;
    }

    public int getNumeroNoches() {
        return numeroNoches;
    }
}