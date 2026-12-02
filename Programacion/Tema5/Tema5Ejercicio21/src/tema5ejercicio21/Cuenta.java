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
    public double ingresar(){
        Scanner entrada = new Scanner(System.in);
        double ingreso;
        
        System.out.println("Introduce la cantidad de dinero que desea ingresar: ");
        ingreso = entrada.nextDouble();
        if(ingreso>0){
           saldo = saldo + ingreso; 
        }else{
            System.out.println("Ingreso rechazado, ingreso menor de 0 euros");
        }    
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
