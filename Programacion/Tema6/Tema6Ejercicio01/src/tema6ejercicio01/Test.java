package tema6ejercicio01;

public class Test {

    public static void main(String[] args) {
        Suma suma = new Suma(3, 4);
        Multiplicacion multiplicacion = new Multiplicacion(7, 9);
        Potencia potencia = new Potencia(3, 4);
        
        System.out.println("Operaciones instanciando los objetos");
        
        suma.realizarOperacion();
        multiplicacion.realizarOperacion();
        potencia.realizarOperacion();
        
        System.out.println("");
        
        Calculadora calcSuma = new Suma(12, 6);
        Calculadora calcMult = new Multiplicacion(6, 6);
        Calculadora calcPote = new Potencia(2, 7);
        
        System.out.println("Operaciones utilizando polimorfismo");
        
        calcSuma.realizarOperacion();
        calcMult.realizarOperacion();
        calcPote.realizarOperacion();
    }
    
}
