package tema5ejercicio23;

public class Test {

    public static void main(String[] args) {
        Taxi taxi1 = new Taxi("1111BBB", "Opel Corsa", 120, 1);
        Autobus autobus1 = new Autobus("2222BBB", "MAN Lion's City", 400, 56);
        
        Taxi taxi2 = new Taxi();
        taxi2.setMatricula("3333BBB");
        taxi2.setModelo("Toyota Corola");
        taxi2.setPotenciaCV(140);
        taxi2.setNumLicencia(2);
        
        Autobus autobus2 = new Autobus();
        autobus2.setMatricula("4444BBB");
        autobus2.setModelo("Mercedes-Benz Citaro");
        autobus2.setPotenciaCV(530);
        autobus2.setNumPlazas(56);
        
        System.out.println("-- TAXI 1 --");
        taxi1.mostrarTaxi();
        System.out.println("");
        System.out.println("-- AUTOBUS 1 --");
        autobus1.mostrarAutobus();
        System.out.println("");
        System.out.println("-- TAXI 2 --");
        System.out.println(taxi2.toString());
        System.out.println("");
        System.out.println("-- AUTOBUS 2 --");
        System.out.println(autobus2.toString());
    }
    
}
