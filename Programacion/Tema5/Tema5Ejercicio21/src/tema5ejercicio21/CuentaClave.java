package tema5ejercicio21;

import java.util.Scanner;

public class CuentaClave extends Cuenta{
    //Atributo subclase
    private String clave;
    
    //Constructores
    public CuentaClave(){
        super();
        clave = "";
    }
    public CuentaClave(double s, String cl){
        super(s);
        clave = cl;
    }
    
    //Getters y Setters
    public String getClave(){
        return clave;
    }
    public void setClave(String cl){
        clave = cl;
    }
    
    //Metodos subclase
    @Override
    public double retirar(){
//        Scanner entrada = new Scanner(System.in);
        double retiro = 0;
//        
//        System.out.println("Introduce la cantidad de dinero que desea retirar: ");
//        retiro = entrada.nextDouble();
        if(super.getSaldo()> 0){
            retiro = super.retirar();
        }
                
        return retiro;
    }
    
    //Mostrar y toString
    public void mostrarCuentaClave(){
        super.mostrarSaldo();
        System.out.println("Clave: " + clave);
    }
    @Override
    public String toString(){
        return super.toString() + ", clave: " + clave;
    }
}
