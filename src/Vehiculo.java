abstract public class Vehiculo {
    private String matricula;

    public Vehiculo(String matricula){
        this.matricula = matricula;
    }

    public abstract double calcularTiempoViaje(double distanciaKm);

    public String getMatricula(){
        return matricula;
    }

}
