package clases;
public class Televisor extends ProductoElectrodomestico{
    private String resolucion;
    private String tamañoPantalla;

    //Metodo Constructor
    public Televisor(String nombre, double precio, int cantidad, String resolucion, String tamañoPantalla) {
        super(nombre, precio, cantidad);
        this.resolucion = resolucion;
        this.tamañoPantalla = tamañoPantalla;
        }
    
        @Override
        public void mostrarInformacion() {
            super.mostrarInformacion();
            System.out.println("Resolucion: " + this.resolucion);
            System.out.println("Tamaño de Pantalla: " + this.tamañoPantalla);
        }

        public String getResolucion() {
            return resolucion;
        }

        public void setResolucion(String resolucion) {
            this.resolucion = resolucion;
        }

        public String getTamañoPantalla() {
            return tamañoPantalla;
        }
        
        public void setTamañoPantalla(String tamañoPantalla) {
            this.tamañoPantalla = tamañoPantalla;
        }
}
