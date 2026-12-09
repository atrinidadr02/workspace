package tema6ejercicio01;

public abstract class Calculadora {
    //Atributos
    private double num;
    
    //Constructores
    public Calculadora(){
        num = 0;
    }
    public Calculadora(double n) {
        num = n;
    }
    
    //Getters y Setters
    public double getNum() {
        return num;
    }

    public void setNum(double n) {
        num = n;
    }
    
    //Otros metodos
    public abstract void realizarOperacion();
    
    //Mostrar y toString
    public void mostrarCalculadora(){
        System.out.println("Numero: " + num);
    }
    @Override
    public String toString() {
        return "Número = " + num;
    }
    
}
