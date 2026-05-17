public class Fontaneria extends Servicio{

    private boolean corteAgua;

    private TipoMaterial tipoMaterial;

    public Fontaneria(String id, String descripcion, String estado, double duracionHoras, boolean corteAgua, TipoMaterial tipoMaterial, double tarifaBase) {
        super(id, descripcion, estado, duracionHoras, tarifaBase);
        this.corteAgua = corteAgua;
        this.tipoMaterial = tipoMaterial;
    }

    @Override
    public double calcularCosto(double tarifaBase){
        double total=tarifaBase;
        if(corteAgua==true){
            total+=10000;
        }
        return total;
    }

    public boolean isCorteAgua() {
        return corteAgua;
    }

    public void setCorteAgua(boolean corteAgua) {
        this.corteAgua = corteAgua;
    }

    public TipoMaterial getTipoMaterial() {
        return tipoMaterial;
    }

    public void setTipoMaterial(TipoMaterial tipoMaterial) {
        this.tipoMaterial = tipoMaterial;
    }
}
