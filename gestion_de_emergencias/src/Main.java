import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import TiposDeEmergencias.Incendio;
import TiposDeEmergencias.Robo;
import TiposDeEmergencias.TipoDeEmergencia;
import configuracion.configuracionInicial;
import enums.NivelDeGravedad;


public class Main {
    public static void main(String[] args) throws Exception {

    
    try (Scanner scanner = new Scanner(System.in)) {
        
            
         

        
        System.out.println("Bienvenido al sistema de gestion de emergencias");
        System.out.println(" Empecemos ingresando los recursos ");

        System.out.println("Digita la Cantidad de carros de Policias ");
        int carroDePolicia = scanner.nextInt();
        System.out.println("Digita Cantidad de policias");
        int policias = scanner.nextInt();
        System.out.println("Digita cantidad de combustible carros de Policias");
        double combustiblePolicia = scanner.nextDouble();
        System.out.println("Digita la Cantidad de carrotanques de Bomberos ");
        int carroTanquesDebomberos = scanner.nextInt();
        System.out.println("Digita Cantidad de Bomberos");
        int cuerpoDeBomberos = scanner.nextInt();
        System.out.println("Digita cantidad de combustible para carrotanques");
        double combustibleBomberos= scanner.nextDouble();
        System.out.println("Digita cantidad de agua para carrotanques");
        double aguaParaCarroTanque= scanner.nextDouble();
        System.out.println("Digita la Cantidad de Ambulancias ");
        int Ambulancia = scanner.nextInt();
        System.out.println("Digita Cantidad de Paramedicos");
        int paraMedicos = scanner.nextInt();
        System.out.println("Digita cantidad de combustible para Ambulancias");
        double combustibleAmbulancias = scanner.nextDouble();

        configuracionInicial.getInstance(carroDePolicia, policias, combustiblePolicia, carroTanquesDebomberos, cuerpoDeBomberos,
        combustibleBomberos,aguaParaCarroTanque,Ambulancia,paraMedicos,combustibleAmbulancias);

        System.out.println("Su configuracion de recursos quedo guardada exitosamente...");
        
        boolean salir = false;
        
        while (!salir) {
        

        System.out.println("___________________menu de opciones _________________");
        System.out.println();
        System.out.println(" 1. Registrar una nueva emergencia");
        System.out.println(" 2. ver estado actual de los recursos");
        System.out.println("3. Atender una emergencia");
        System.out.println("4. Mostrar estadisticas del dia ");
        
        int opciones = scanner.nextInt();
        
        switch ( opciones) {
            case 1 : System.out.println("Registrar emergencia :");
             System.out.println(" Tipo de emergencia ");
             System.out.println("1. Incendio ");
             System.out.println("2. Accidente vehicular ");
             System.out.println("3. Robo");
               opciones = scanner.nextInt();
               switch (opciones) {
                case 1:System.out.println( "Incendio");
                     System.out.println("1. casa ");
                     System.out.println(" 2. Bosque");
                     System.out.println("3. Carro");
                     System.out.println("4. Moto");
                     opciones = scanner.nextInt();

                   switch (opciones) {
                    case 1:
                        
                        break;
                   
                    default:
                        break;
                   }

                     
                    break;
               
                default:
                    break;
               }
                
                
                break;

            case 2: System.out.println("Viendo recursos : ");

                
                
                break;

            case 3: System.out.println("Atender emergencia :");
                
                break;

            case 4:System.out.println("Mostrandor estadisticas");
                
                break;
            case 5 : salir = true;
            break;
            default:
                break;
        }
        }
        


         
    }
        
    }
}
