package tema6ejercicio01;

public class Suma extends Calculadora{
    //Atributos
    private double sumando;
    
    //Constructores
    public Suma(){
        super();
        sumando = 0;
    }
    public Suma(double s, Double n) {
        super(n);
        sumando = s;
    }
    
    //Getters y Setters
    public double getSumando() {
        return sumando;
    }

    public void setSumando(double s) {
        sumando = s;
    }
    
    //Otros metodos
    @Override
    public void realizarOperacion(){
        System.out.println("La suma de " + getNum() + " + " + sumando + " es igual a: " + (getNum() + sumando));
    }
    
    //Mostrar y toString
    public void mostrarSuma(){
        super.mostrarCalculadora();
        System.out.println("Sumando = " + sumando);
    }

    @Override
    public String toString() {
        return super.toString() + ", sumando = " + sumando;
    }
    
}
