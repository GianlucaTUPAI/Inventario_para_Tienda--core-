package clases;

public class Aplicacion {

public static void main(String [] args) {

    //creamos objetos
    ProductoElectrodomestico pcGamer1 = new ProductoElectrodomestico("Asus1", 1000000, 10);
    ProductoElectrodomestico pcGamer2 = new ProductoElectrodomestico("Asus2", 1000000,10);
    ProductoElectrodomestico pcGamer3 = new ProductoElectrodomestico("Asus3", 1000000,10);
    ProductoElectrodomestico pcGamer4 = new ProductoElectrodomestico("Asus4", 1000000,10);
    ProductoElectrodomestico tvLG1 = new ProductoElectrodomestico("LG1", 100000,10);
    ProductoElectrodomestico tvLG2 = new ProductoElectrodomestico("LG2", 100000, 10);
    ProductoElectrodomestico tvLG3 = new ProductoElectrodomestico("LG3", 100000, 10);
    ProductoElectrodomestico iphone13_1 = new ProductoElectrodomestico("Iphone 13_1", 800000, 10);
    ProductoElectrodomestico iphone13_2 = new ProductoElectrodomestico("Iphone 13_2", 800000, 10);
    ProductoElectrodomestico iphone13_3 = new ProductoElectrodomestico("Iphone 13_3", 800000,10);

    System.out.println("----------------------------");

    //agregamos los productos
    TiendaElectronica tienda = new TiendaElectronica();
    tienda.agregarProducto(pcGamer1);
    tienda.agregarProducto(pcGamer2);
    tienda.agregarProducto(pcGamer3);
    tienda.agregarProducto(pcGamer4);
    tienda.agregarProducto(tvLG1);
    tienda.agregarProducto(tvLG2);
    tienda.agregarProducto(tvLG3);
    tienda.agregarProducto(iphone13_1);
    tienda.agregarProducto(iphone13_2);
    tienda.agregarProducto(iphone13_3);
    
    System.out.println("----------------------------");

    // Mostrar todos los productos disponibles
    tienda.mostrarProductosDisponibles();

    System.out.println("----------------------------");

    //realizamos ventas
    tienda.venderProducto("Asus1", 1);
    tienda.venderProducto("LG1", 2);

    //mostrar inventario despues de las ventas
    tienda.mostrarProductosDisponibles();

    }
}
