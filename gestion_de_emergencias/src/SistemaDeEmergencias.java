import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import TiposDeEmergencias.Incendio;
import TiposDeEmergencias.Robo;
import TiposDeEmergencias.TipoDeEmergencia;

public class SistemaDeEmergencias {
    @param entrada
    @param Incendio
    @param AccidenteVehicular
    @param Robo
    public static Emergencia tipoEmergencia (Scanner entrada,Emergencia Incendio,Emergencia AccidenteVehicular,Emergencia Robo){
        List<Emergencia> emergencia = new ArrayList<>(tipoEmergencia(entrada, Incendio, AccidenteVehicular, Robo));
        List<TipoDeEmergencia> tipoDeEmergencias = new ArrayList<>();
        List<Robo> robo = new ArrayList<>();
        System.out.println("Seleccionar tipo de emergencia");  
        System.out.println("1. Incendio ");
        System.out.println("2. Accidente vehicular ");
        System.out.println("3. Robo");

        int opciones ;

        switch (opciones) {
            case 1 : System.out.println("Has seleccionado incendio");
                
                break;
        
            default:
                break;
        }

        
    }
    
    

}
