package clases;

import java.util.ArrayList;
public class TiendaElectronica {
    private ArrayList<ProductoElectrodomestico> listaDeProductos;

    public TiendaElectronica(){
    listaDeProductos = new ArrayList<ProductoElectrodomestico>();
    }

    //metodo para agregar producto
    public void agregarProducto(ProductoElectrodomestico producto){
            this.listaDeProductos.add(producto);
            System.out.println("Has agregado a tu carrito: " + producto.getNombre() + ".");
    }
    
    //metodo para mostrar los productos
    public void mostrarProductosDisponibles(){
        if (listaDeProductos.size() == 0){
            System.out.println("No hay productos disponibles");
        } else {
            System.out.println("Los productos que tenemos disponibles son: ");
            for (int i = 0; i < listaDeProductos.size(); i++){
                listaDeProductos.get(i).mostrarInformacion();
            }
        }
    }

    //Metodo para buscar un producto por su nombre
    public ProductoElectrodomestico buscarProducto(String nombre){
        for (int i = 0; i < listaDeProductos.size(); i++){
            ProductoElectrodomestico producto = listaDeProductos.get(i);
            if (producto.getNombre().equals(nombre)) {
                System.out.println("El producto que buscas es: " + producto.getNombre());
                return producto;
            } else {
                System.out.println("No tenemos ese producto");
            }
        }
        return null;
    }

    //Metodo para remover producto al vender
    public void venderProducto(String nombre, int cantidadVendida){
    ProductoElectrodomestico producto = buscarProducto(nombre);
        if(producto == null){
            return;
            }
            if (producto.getCantidadDisponible() >= cantidadVendida && cantidadVendida > 0) {
                producto.setCantidadDisponible(producto.getCantidadDisponible() - cantidadVendida);
                System.out.println("Se vendio la cantidad de: " + cantidadVendida + " " + producto.getNombre());
            } else if (producto.getCantidadDisponible() > 0) {
                    System.out.println("Nos queda menos de lo que necesitas");
            } else {
                    System.out.println("No hay suficiente");
            }
        }
}
