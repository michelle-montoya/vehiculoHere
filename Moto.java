public class Moto extends Vehiculo {
    private Integer cilindraje;

    public Moto(String marca, String modelo, Integer cilindraje) {
        super(marca, modelo);
        this.cilindraje = cilindraje;
    }
    public Integer getCilindraje(){
        return this.cilindraje;
    }
    public void mostrarInformacion(){
        System.out.println("ese es el numero de puertas: " + cilindraje);
    }
}
