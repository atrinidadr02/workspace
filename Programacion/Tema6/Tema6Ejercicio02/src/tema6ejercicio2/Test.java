package tema6ejercicio2;

public class Test {

    public static void main(String[] args) {
        Alumno alumno1 = new Alumno ("Paco", "3º A");
        Profesor profesor1 = new Profesor("Antonio", "Matemáticas");
        
        System.out.println("Primer saludo");
        System.out.println(alumno1.saludar());
        System.out.println(profesor1.saludar());
        
        System.out.println("");
        
        Persona alumno2 = new Alumno("Luis", "2º C");
        Persona profesor2 = new Profesor("Pedro", "Inglés");
        
        System.out.println("Segundo saludo, con polimorfismo");
        System.out.println(alumno2.saludar());
        System.out.println(profesor2.saludar());
    }
    
}
