package clases;
public class ComputadoraPortatil extends ProductoElectrodomestico {
    private String memoriaRam;
    private String marca;

    //Metodo Constructor
    public ComputadoraPortatil(String nombre, double precio, int cantidad, String memoriaRam, String marca) {
        super(nombre, precio, cantidad);
        this.memoriaRam = memoriaRam;
        this.marca = marca;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Memoria RAM: " + getMemoriaRam());
        System.out.println("Marca: " + getMarca());
    }

    public String getMemoriaRam() {
        return memoriaRam;
    }

    public void setMemoriaRam(String memoriaRam) {
        this.memoriaRam = memoriaRam;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
}
