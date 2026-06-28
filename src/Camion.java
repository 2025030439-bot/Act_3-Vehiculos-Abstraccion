public class Camion extends Vehiculo{
    private static final double vel_prom = 80.0;

    public Camion(String matricula) {
        super(matricula);
    }

    @Override
    public double calcularTiempoViaje(double distanciaKm) {
        return distanciaKm / vel_prom;
    }
}
