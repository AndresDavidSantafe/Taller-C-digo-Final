import java.util.ArrayList;

public class OrdenServicio {
    private String numero;

    private ArrayList<Material> listMateriales;
    private Vivienda theVivienda;
    private Tecnico theTecnico;
    private Servicio theServicio;

    public OrdenServicio(String numero) {
        this.numero = numero;
        listMateriales = new ArrayList<>();
    }



    public double calcularCostoTotal(){
        return 0;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public ArrayList<Material> getListMateriales() {
        return listMateriales;
    }

    public void setListMateriales(ArrayList<Material> listMateriales) {
        this.listMateriales = listMateriales;
    }

    public Vivienda getTheVivienda() {
        return theVivienda;
    }

    public void setTheVivienda(Vivienda theVivienda) {
        this.theVivienda = theVivienda;
    }

    public Tecnico getTheTecnico() {
        return theTecnico;
    }

    public void setTheTecnico(Tecnico theTecnico) {
        this.theTecnico = theTecnico;
    }

    public Servicio getTheServicio() {
        return theServicio;
    }

    public void setTheServicio(Servicio theServicio) {
        this.theServicio = theServicio;
    }
}
