package clases;
public class ProductoElectrodomestico {
    public String nombre;
    public double  precio;
    public int cantidadDisponible;

    //Metodo Constructor
    public ProductoElectrodomestico(String nombre, double precio, int cantidadDisponible){
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadDisponible = cantidadDisponible;
    }

    //Constructor sobrecargado
    public ProductoElectrodomestico(String nombre, int precio){
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadDisponible = 0;
    }

    //Getters 

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }

    //Setters

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setCantidadDisponible(int cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }

    public void mostrarInformacion(){
        System.out.println("Nombre: " + this.nombre + ".");
        System.out.println(" Precio: $" + this.precio + ".");
        System.out.println(" Cantidad Disponible: " + this.cantidadDisponible + ".");

    }

}
