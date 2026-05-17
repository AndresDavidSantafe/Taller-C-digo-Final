import java.util.ArrayList;

public class Empresa {

    private String nit;
    private String nombre;

    private ArrayList<Servicio> listaServicios;
    private ArrayList<OrdenServicio> listaOrdenesServicio;
    private ArrayList<Vivienda> listaViviendas;
    private ArrayList<Tecnico> listaTecnicos;
    private ArrayList<Material> listaMateriales;

    public Empresa(String nit, String nombre) {
        this.nit = nit;
        this.nombre = nombre;
        listaServicios = new ArrayList<>();
        listaOrdenesServicio = new ArrayList<>();;
        listaViviendas = new ArrayList<>();;
        listaTecnicos = new ArrayList<>();;
        listaMateriales = new ArrayList<>();;
    }


    public boolean registrarTecnico(Tecnico tecnico){
            for(int i=0;i<listaTecnicos.size();i++){
                if(listaTecnicos.get(i).identificacion().equals(tecnico.identificacion())){
                    return false;

                }
            }
        listaTecnicos.add(tecnico);
        return true;
    }
    public boolean registrarVivienda(Vivienda vivienda){
        for(int i=0;i<listaViviendas.size();i++){
            if(listaViviendas.get(i).direccion().equals(vivienda.direccion())){
                return false;
            }

        }
        listaViviendas.add(vivienda);
        return true;
    }

    public ArrayList<Servicio> obtenerListaServiciosDireccion(Vivienda direccion){
        ArrayList<Servicio> listaServicios=new ArrayList<>();
        for(int i=0;i<listaServicios.size();i++){
            OrdenServicio intermedio=listaServicios.get(i).getTheOrdenServicio();
            if(intermedio.getTheVivienda().equals(direccion)){
                listaServicios.add(listaServicios.get(i));
            }
        }
        return listaServicios;
    }

    public boolean actualizarEstadoServicio(Servicio servicio,String estado){
        for(int i=0;i<listaServicios.size();i++){
            if(listaServicios.get(i).getId().equals(servicio.getId())){
                listaServicios.get(i).setDescripcion(estado);
                return true;
            }
        }
        return false;
    }

    public double calcularCostoTotal(Vivienda vivienda){
        ArrayList<OrdenServicio> ordenesAsociadas=new ArrayList<>();
        double total=0;
        for(OrdenServicio orden:listaOrdenesServicio){
            if(orden.getTheVivienda().equals(vivienda)){
                ordenesAsociadas.add(orden);
            }
        }
        for(OrdenServicio ordenSumar:ordenesAsociadas){
            Servicio servicio=ordenSumar.getTheServicio();
                total += servicio.calcularCosto(servicio.getTarifaBase());
        }
        return total;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Servicio> getListaServicios() {
        return listaServicios;
    }

    public void setListaServicios(ArrayList<Servicio> listaServicios) {
        this.listaServicios = listaServicios;
    }

    public ArrayList<OrdenServicio> getListaOrdenesServicio() {
        return listaOrdenesServicio;
    }

    public void setListaOrdenesServicio(ArrayList<OrdenServicio> listaOrdenesServicio) {
        this.listaOrdenesServicio = listaOrdenesServicio;
    }

    public ArrayList<Vivienda> getListaViviendas() {
        return listaViviendas;
    }

    public void setListaViviendas(ArrayList<Vivienda> listaViviendas) {
        this.listaViviendas = listaViviendas;
    }

    public ArrayList<Tecnico> getListaTecnicos() {
        return listaTecnicos;
    }

    public void setListaTecnicos(ArrayList<Tecnico> listaTecnicos) {
        this.listaTecnicos = listaTecnicos;
    }

    public ArrayList<Material> getListaMateriales() {
        return listaMateriales;
    }

    public void setListaMateriales(ArrayList<Material> listaMateriales) {
        this.listaMateriales = listaMateriales;
    }
}
