package tema5ejercicio21;

import java.util.Scanner;

public class Cuenta {
    //Atributo
    private double saldo;
    
    //Constructores
    public Cuenta(){
        saldo = 0;
    }
    public Cuenta(double s){
        saldo = s;
    }
    
    //Getters y Setters
    public double getSaldo(){
        return saldo;
    }
    public void setSaldo(double s){
        saldo = s;
    }
    
    //Otros métodos
    public static double pedirCantidad(){
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Escribe la cantidad que desee");
        double cantidad = entrada.nextDouble();
        
        return cantidad;
    }
    public double ingresar(){
        saldo = saldo + pedirCantidad();   
        return saldo;
    }
    public double retirar(){
        Scanner entrada = new Scanner(System.in);
        double retiro;
        
        System.out.println("Introduce la cantidad de dinero que desea retirar: ");
        retiro = entrada.nextDouble();
        saldo = saldo - retiro;
        
        return saldo;
    }
    
    //Mostrar y toString
    public void mostrarSaldo(){
        System.out.println("Saldo: " + saldo);
    }
    @Override
    public String toString(){
        return "Saldo: " + saldo;
    }    
}
