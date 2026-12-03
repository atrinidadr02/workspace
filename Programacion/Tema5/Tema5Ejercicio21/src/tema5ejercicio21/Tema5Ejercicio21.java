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
    
    public static double pedirNumero(){
        Scanner entrada = new Scanner(System.in);
        double dinero;
        
        System.out.println("Introduce la cantidad que desee: ");
        dinero = entrada.nextDouble();
        
        return dinero;
    }
    
    public static String pedirClave(){
        Scanner entrada = new Scanner(System.in);
        String clave;
        
        System.out.println("Introduce la clave que desee: ");
        clave = entrada.nextLine();
        
        return clave;
    }
    
    public static void ejecutarOpcion(int opcion){
        switch(opcion){
            case 1:
                cuenta = new CuentaClave();
                pedirClave();
                cuenta.setSaldo(0);
                System.out.println("Cuenta creada con exito");
                break;
                
            case 2: 
                cuenta = new CuentaClave();
                pedirClave();
                System.out.println("Ingresa la cantidad inicial de tu cuenta");
                cuenta.setSaldo(pedirNumero());
                System.out.println("Cuenta creada con exito");
                break;
                
            case 3:
                if(cuenta != null){
                    System.out.println("Modo ingreso activado");
                    cuenta.setSaldo(cuenta.ingresar(pedirNumero()));
                }else{
                    System.out.println("Debes crear una cuenta antes");
                }
                break;
                
            case 4:
                if(cuenta != null){
                    System.out.println("Modo retiro activado");
                    cuenta.setSaldo(cuenta.retirar(pedirNumero()));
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