public class Avion extends Vehiculo{
    private static final double vel_prom = 600.0;

    public Avion(String matricula) {
        super(matricula);
    }

    @Override
    public double calcularTiempoViaje(double distanciaKm) {
        return distanciaKm / vel_prom;
    }
}
