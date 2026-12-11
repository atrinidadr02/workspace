package tema6ejercicio01;

public abstract class Calculadora {
    //Atributos
    private int num;
    
    //Constructores
    public Calculadora(){
        num = 0;
    }
    public Calculadora(int n) {
        num = n;
    }
    
    //Getters y Setters
    public int getNum() {
        return num;
    }

    public void setNum(int n) {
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
