public class Carpinteria extends Servicio {

    private boolean isTrabajoEstructural;
    private boolean herramientaPesada;

    public Carpinteria(String id, String descripcion, String estado, double duracionHoras, boolean isTrabajoEstructural, boolean herramientaPesada, double tarifaBase) {
        super(id, descripcion, estado, duracionHoras, tarifaBase);
        this.isTrabajoEstructural = isTrabajoEstructural;
        this.herramientaPesada = herramientaPesada;
    }

    @Override
    public double calcularCosto(double tarifa){
        double total=tarifa;
            if(herramientaPesada==true){
            total+=10000;
        }
        return total;
    }

    public boolean isTrabajoEstructural() {
        return isTrabajoEstructural;
    }

    public void setTrabajoEstructural(boolean trabajoEstructural) {
        isTrabajoEstructural = trabajoEstructural;
    }

    public boolean isHerramientaPesada() {
        return herramientaPesada;
    }

    public void setHerramientaPesada(boolean herramientaPesada) {
        this.herramientaPesada = herramientaPesada;
    }
}
