package tema5ejercicio25;

import java.util.Scanner;

public class Test {

    public static void main(String[] args) {
        Servidor servidor1 = new Servidor(32, 500, "Intel Core Ultra 5 250K Plus", "RTX 3090", 799, 24, "Logitech", "Razer");
        Servidor servidor2 = new Servidor(64, 1000, "AMD Ryzen 5 9600X", "RTX 5090", 1899, 21, "Logitech", "Logitech");
        Portatil portatil1 = new Portatil(16, 500, "Intel Core Ultra 5 250K Plus", "RTX 2060", 699, 18, "ASUS", 1200);
        Portatil portatil2 = new Portatil(32, 1000, "AMD Ryzen 7 9800X3D", "RTX 3070", 999, 19, "HP", 1350);//Creamos dos servidores y dos portatiles de forma parametrizada
        
        Servidor servidor3 = new Servidor();
        System.out.println("Introduce los datos que falten del servidor 3");
        servidor3.setCantidadRAM(32);
        servidor3.setCapacidadDD(discoDuro());
        servidor3.setModeloProces(elegirProcesador());
        servidor3.setModeloTarjetaGraf("RTX 3070");
        servidor3.setPrecio(pedirPrecio());
        servidor3.setTamañoMonitor(pedirMonitor());
        servidor3.setModeloTeclado("Razer");
        servidor3.setModeloRaton("Razer");//Creamos un servidor llamando al metodo para los atributos que pedía crear uno específico 
        
        System.out.println("");
        
        Portatil portatil3 = new Portatil();
        System.out.println("Introduce los datos que falten del portatil 3");
        portatil3.setCantidadRAM(16);
        portatil3.setCapacidadDD(discoDuro());
        portatil3.setModeloProces(elegirProcesador());
        portatil3.setModeloTarjetaGraf("RTX 2080");
        portatil3.setPrecio(pedirPrecio());
        portatil3.setTamañoPantalla(19);
        portatil3.setMarca("ASUS");
        portatil3.setPeso(900);//Creamos un portatil llamando al metodo para los atributos que pedía crear uno específico 
        
        System.out.println("-- SERVIDOR 1 --");
        servidor1.mostrarServidor();
        System.out.println("");
        System.out.println("-- SERVIDOR 2 --");
        servidor2.mostrarServidor();
        System.out.println("");
        System.out.println("-- SERVIDOR 3 --");
        servidor3.mostrarServidor();
        System.out.println("");
        System.out.println("-- PORTATIL 1 --");
        portatil1.mostrarPortatil();
        System.out.println("");
        System.out.println("-- PORTATIL 2 --");
        portatil2.mostrarPortatil();
        System.out.println("");
        System.out.println("-- PORTATIL 3 --");
        portatil3.mostrarPortatil();//Mostramos los resultados de todos los portátiles y servidores
    }
    
    public static int discoDuro(){ //Creo un metodo para comprobar que la capacidad del disco que introduzcan sea multiplo de 5
        Scanner entrada = new Scanner(System.in);
        int capacidadDD;
        
        System.out.println("Introduce la cantidad del disco duro, debe ser multiplo de 5");
        do{
            capacidadDD = entrada.nextInt();
            if(capacidadDD%5 != 0){
                System.out.println("El número que has introducido no es multiplo de 5");
            }
        }while(capacidadDD%5 != 0);//Pedimos la cantidad hasta que nos introduzcan lo que queremos y una vez lo tengamos devolvemos ese valor
        
        return capacidadDD;
    }
    
    public static void mostrarProcesadores(){ // Metodo para mostrar una lista de procesadores 
        System.out.println("-- LISTA DE PROCESADORES --");
        System.out.println(" 1-AMD Ryzen 9 9950X3D");
        System.out.println(" 2-AMD Ryzen 7 9800X3D");
        System.out.println(" 3-AMD Ryzen 5 9600X");
        System.out.println(" 4-Intel Core Ultra 7 270K Plus");
        System.out.println(" 5-Intel Core Ultra 5 250K Plus");
    }
    
    public static String elegirProcesador(){ //Método para seleccionar el procesador
        Scanner entrada = new Scanner(System.in);
        String procesador = "";
        int opcion;
        
        do{
            mostrarProcesadores();
            System.out.println("Introduce el número del procesador que desees");
            opcion = entrada.nextInt();
            if(opcion>5 && opcion<1){
                System.out.println("Introduce un procesador que este en la lista");
            }
        }while(opcion>5 && opcion<1);//Pediremos un número del 1 al 5 hasta que lo introduzcan para seleccionar un procesador
        
        switch (opcion) {
            case 1:
                procesador = "AMD Ryzen 9 9950X3D";
                break;
            case 2:
                procesador = "AMD Ryzen 7 9800X3D";
                break;
            case 3:
                procesador = "AMD Ryzen 5 9600X";
                break;
            case 4:
                procesador = "Intel Core Ultra 7 270K Plus";
                break;
            case 5:
                procesador = "Intel Core Ultra 5 250K Plus";
                break; // Cada número pertenece a un procesador, sera lo que se devuelva
        }
        return procesador;
    }
    
    public static double pedirPrecio(){ //Creamos un método para pedir el precio hasta que nos introduzcan uno mayor que 0
        Scanner entrada = new Scanner(System.in);
        double precio;
        
        System.out.println("Introduce el precio, debera ser mayor que 0: ");
        do{
            precio = entrada.nextDouble();
            if(precio<=0){
                System.out.println("Introduce un precio mayor");
            }
        }while(precio<0);//Una vez nos introduzca un precio mayor que 0, devolveremos ese valor
        
        return precio;
    }
    
    public static int pedirMonitor(){ //Método para pedir el tamaño del monitor hasta que sea mayor de 14
        Scanner entrada = new Scanner(System.in);
        int tamanio;
        
        System.out.println("Introduce el tamaño del monitor, debe ser mayor de 14 pulgadas:");
        do{
            tamanio = entrada.nextInt();
            if(tamanio<14){
                System.out.println("Tamaño menor de 14 pulgadas, introduce otro tamaño");
            }
        }while(tamanio<14);//Una vez nos introduzca un tamaño mayor que 14, devolveremos ese valor
        
        return tamanio;
    }
    
    
    
}
