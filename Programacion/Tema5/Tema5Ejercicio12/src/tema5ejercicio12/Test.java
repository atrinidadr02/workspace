package tema5ejercicio12;

import java.util.Scanner;

public class Test {

    
    public static double calcularHipotenusa(Triangulo t) { // Método para calcular la hipotenusa recibiendo un objeto Triangulo
        double c1 = t.getCateto1();
        double c2 = t.getCateto2(); //Obtenemos los dos catetos
        return Math.hypot(c1, c2); //Devolvemos la hipotenusa
    }

    
    public static void mostrarResultados(Triangulo t, double hipotenusa) { //Método para mostrar los resultados por pantalla
        System.out.println("--- Resultados del Triángulo ---");
        System.out.println("Cateto 1: " + t.getCateto1());
        System.out.println("Cateto 2: " + t.getCateto2());
        System.out.printf("Hipotenusa: " + hipotenusa);
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); // Creamos el Scanner
        
        System.out.print("Introduce la longitud del cateto 1: ");
        double c1 = entrada.nextDouble(); //Pedimos el rpimer cateto

        System.out.print("Introduce la longitud del cateto 2: ");
        double c2 = entrada.nextDouble(); //Pedimos el segundo cateto

        Triangulo triangulo = new Triangulo(c1, c2);//Creamos el triangulo de forma parametrizada con ambos catetos

        double hipotenusa = calcularHipotenusa(triangulo); //Calculamos la hipotenusa con el tamaño de esos catetos

        mostrarResultados(triangulo, hipotenusa);// Llamamos al método que muestra los resultados

    }
    
}
