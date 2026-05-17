public class Electricista extends Servicio{

    private boolean trabajoAlturas;
    private int cantidadCircuitos;

    public Electricista(String id, String descripcion, String estado, double duracionHoras, boolean trabajoAlturas, int cantidadCircuitos, double tarifaBase) {
        super(id, descripcion, estado, duracionHoras, tarifaBase);
        this.trabajoAlturas = trabajoAlturas;
        this.cantidadCircuitos = cantidadCircuitos;
    }
    @Override
    public double calcularCosto(double tarifa){
        double total=tarifa;
        if(trabajoAlturas==true){
            total+=20000;
        }
        return total;
    }

    public boolean isTrabajoAlturas() {
        return trabajoAlturas;
    }

    public void setTrabajoAlturas(boolean trabajoAlturas) {
        this.trabajoAlturas = trabajoAlturas;
    }

    public int getCantidadCircuitos() {
        return cantidadCircuitos;
    }

    public void setCantidadCircuitos(int cantidadCircuitos) {
        this.cantidadCircuitos = cantidadCircuitos;
    }
}
