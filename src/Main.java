import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Vehiculo> flota = new ArrayList<>();

        flota.add(new Camion("ABC-123"));
        flota.add(new Avion("AERO-777"));

        double distanciaKm = 1200.0;

        System.out.println(" DISTANCIA A RECORRER: " + distanciaKm + " km");

        for (Vehiculo v : flota) {
            double horasEstimadas = v.calcularTiempoViaje(distanciaKm);

            String tipoTexto = (v instanceof Camion) ? "Camión" : "Avión";

            System.out.printf("%s [Matrícula: %s] Tiempo estimado: %f horas\n",
                    tipoTexto, v.getMatricula(), horasEstimadas);
        }
    }
}
