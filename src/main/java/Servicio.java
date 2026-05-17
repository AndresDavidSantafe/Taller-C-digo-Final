public  abstract class Servicio {

    protected String id;
    protected String descripcion;
    protected String estado;
    protected double duracionHoras;
    protected double tarifaBase;

    protected OrdenServicio theOrdenServicio;

    public Servicio(String id, String descripcion, String estado, double duracionHoras, double tarifaBase) {
        this.id = id;
        this.descripcion = descripcion;
        this.estado = estado;
        this.duracionHoras = duracionHoras;
        this.tarifaBase=tarifaBase;
    }

    public abstract  double calcularCosto(double tarifaBase);

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(double duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    public OrdenServicio getTheOrdenServicio() {
        return theOrdenServicio;
    }

    public void setTheOrdenServicio(OrdenServicio theOrdenServicio) {
        this.theOrdenServicio = theOrdenServicio;
    }

    public double getTarifaBase() {
        return tarifaBase;
    }

    public void setTarifaBase(double tarifaBase) {
        this.tarifaBase = tarifaBase;
    }
}
