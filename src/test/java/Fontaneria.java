import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class Fontaneria {

    public static final Logger LOG=Logger.getLogger(EmpresaTest.class.getName());

    public static Empresa empresa=new Empresa("12345", "kokrico");
    public static Servicio serv1= new Fontaneria(false, TipoMaterial.PVC);
    public static Servicio serv2= new Carpinteria("2543241","arriba danio", "process",14, true,true);

    public static ArrayList<Servicio> listServicios;

    @BeforeEach
    public void agregarLista(){
        listServicios.add(serv1);


    }




    @Test
    public void validarMetodoCalcularCosto(){
        LOG.info("inicio prueba");
        double esperado=54532;
        double total=serv1.calcularCosto(2000);
        assertNotEquals(esperado, total);
        LOG.info("fin de la prueba");
    }
}
