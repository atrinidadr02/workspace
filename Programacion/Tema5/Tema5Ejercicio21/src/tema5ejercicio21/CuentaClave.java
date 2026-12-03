package tema5ejercicio21;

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
    public double retirar(double retiro){
        if(super.getSaldo()>=retiro){
            super.setSaldo(super.getSaldo() - retiro);
        }else {
            System.out.println("Retiro rechazado, se ha intentado retirar más dinero del disponible");
        }
        
        
        return super.getSaldo();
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
