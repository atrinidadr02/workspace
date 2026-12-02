package tema5ejercicio21;

import java.util.Scanner;

public class Tema5Ejercicio21 {
    
    static CuentaClave cuenta = null;
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcion;
        do{
            mostrarMenu();
            opcion = entrada.nextInt();
            ejecutarOpcion(opcion); 
        }while(opcion!=6);

    }
    
    public static void mostrarMenu(){
        System.out.println("--- MENU DE OPCIONES ---");
        System.out.println("  1-Crear cuenta vacía");
        System.out.println("  2-Crear cuenta con saldo inicial");
        System.out.println("  3-Ingresar dinero");
        System.out.println("  4-Retirar dinero");
        System.out.println("  5-Ver saldo");
        System.out.println("  6-Salir");
    }
    
    public static String pedirClave(){
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Introduce una clave");
        String clave = entrada.nextLine();
        
        return clave;
    }
    
    public static void ejecutarOpcion(int opcion){
        switch(opcion){
            case 1:
                cuenta = new CuentaClave();
                cuenta.setClave(pedirClave());
                break;
                
            case 2: 
                cuenta = new CuentaClave();
                cuenta.setClave(pedirClave());
                cuenta.setSaldo(cuenta.ingresar());
                break;
                
            case 3:
                if(cuenta != null){
                    cuenta.setSaldo(cuenta.ingresar());
                }else{
                    System.out.println("Debes crear una cuenta antes");
                }
                break;
                
            case 4:
                if(cuenta != null){
                    cuenta.setSaldo(cuenta.retirar());
                }else{
                    System.out.println("Debes crear una cuenta antes");
                }
                break;
                
            case 5:
                if(cuenta != null){
                    cuenta.mostrarSaldo();
                }else{
                    System.out.println("Debes crear una cuenta antes");
                }
                break;
                
            case 6:
                System.out.println("Saliendo del cajero ...");
                break;
                
            default:
                System.out.println("Opción no valida, debes seleccionar una opción válida en el menu");                              
        }
    }    
}