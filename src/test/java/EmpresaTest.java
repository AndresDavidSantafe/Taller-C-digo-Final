import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

public class EmpresaTest {

    public static final Logger LOG=Logger.getLogger(EmpresaTest.class.getName());

    public static Empresa empresa=new Empresa("12345", "texaco");
    public static OrdenServicio orden1=new OrdenServicio("1");
    public static OrdenServicio orden2=new OrdenServicio("2");
    public static Servicio serv1= new Carpinteria("C01", "Arreglo puerta", "pendiente", 4.0, true, true);
    public static Servicio serv2= new Carpinteria("12546", "agua","13", 15, true,true);
    public static Servicio serv3= new Electricista("E01", "Instalacion luces", "pendiente", 3.5, true, 4);
    public static Servicio serv4= new Fontaneria("F01", "Reparar tuberia cocina", "en proceso", 2.0, true, TipoMaterial.PVC);
    public static Servicio serv5= new Fontaneria("13658", "arreglar llave baño", "en proceso", 15, false, TipoMaterial.PVC);

    public static Tecnico tec1=new Tecnico("juan", "12345", "alta", 14);
    public static Tecnico tec2=new Tecnico("juan", "12345", "alta", 14);

    public static Vivienda vivienda1=new Vivienda("bogota", 3, TipoInmueble.APARTAMENTO);
    public static Vivienda vivienda2=new Vivienda("Armenia", 8,TipoInmueble.CASA);



    public static ArrayList<OrdenServicio> listasOrdenes=new ArrayList<>();
    public static ArrayList<Servicio> listaServicios=new ArrayList<>();
    public static ArrayList<Vivienda> listaViviendas=new ArrayList<>();
    public static ArrayList<Tecnico> listaTecnicos=new ArrayList<>();

    @BeforeEach
    public void listas(){
        listasOrdenes.add(orden1);
        listasOrdenes.add(orden2);

        listaServicios.add(serv1);
        listaServicios.add(serv2);
        listaServicios.add(serv3);
        listaServicios.add(serv4);
        listaServicios.add(serv5);

        listaViviendas.add(vivienda1);
        listaViviendas.add(vivienda2);

        listaTecnicos.add(tec1);
        listaTecnicos.add(tec2);

        empresa.setListaOrdenesServicio(listasOrdenes);
        empresa.setListaServicios(listaServicios);
        empresa.setListaViviendas(listaViviendas);

        orden1.setTheServicio(serv2);
        orden1.setTheVivienda(vivienda1);

        orden2.setTheServicio(serv1);
        orden2.setTheVivienda(vivienda1);

    }

    @Test
    public void verificarRegistrarTecnico(){
        LOG.info("inicio prueba 1");
        Tecnico newTecnico= new Tecnico("pedro", "12345", "baja", 3);
        boolean resultado=empresa.registrarTecnico(newTecnico);
        assertFalse(resultado);
        LOG.info("fin prueba 2");
    }
    @Test
    public void verificarmetodoServiciosDireccion(){
        LOG.info("inicio prueba 1");

        ArrayList<Servicio> listEsperada=new ArrayList<>();
        listEsperada.add(serv1);
        listEsperada.add(serv2);
        ArrayList<Servicio> resultado=empresa.obtenerListaServiciosDireccion(vivienda1);
        assertIterableEquals(listEsperada, resultado);
        LOG.info("fin prueba 2");
    }


    @Test
    public void verificarMetodoActualizarEstado(){
        LOG.info("inicio prueba 1");
        String desc="";
        boolean resultado=empresa.actualizarEstadoServicio(serv1, desc);
        assertTrue(resultado);
        LOG.info("fin prueba 2");
    }

    @Test
    public void verificarMetodocalcularCosto(){
        LOG.info("inicio prueba 1");
        double comparado=0;
        String desc="";
        double result=empresa.calcularCostoTotal(vivienda1);
        assertNotEquals(comparado, result);
        LOG.info("fin prueba 2");
    }
}
