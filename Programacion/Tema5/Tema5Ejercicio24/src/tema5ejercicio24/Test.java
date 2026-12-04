package tema5ejercicio24;

public class Test {

    public static void main(String[] args) {
        ProductosFrescos productoFresco = new ProductosFrescos("12-12-2026", 3123, "2-12-2026", "España");
        ProductosRefrigerados productoRefrigerado = new ProductosRefrigerados("26-12-2026", 1111, 5555);
        ProductosCongelados productoCongelado = new ProductosCongelados();
        
        productoCongelado.setFechaCaducidad("1-3-2027");
        productoCongelado.setNumeroLote(3333);
        productoCongelado.setTemperatura(-12);
        
        System.out.println("-- PRODUCTO FRESCO --");
        productoFresco.mostrarProductosFrescos();
        System.out.println("");
        System.out.println("-- PRODUCTO REFRIGERADO --");
        productoRefrigerado.mostrarProductosRefrigerados();
        System.out.println("");
        System.out.println("-- PRODUCTO CONGELADO --");
        System.out.println(productoCongelado.toString());
    }
    
}
