import java.util.ArrayList;

public class Empresa {
    private String nombre;
    private ArrayList<Vehiculo> listaVehiculos;

    public Empresa(String nombre) {
        this.nombre = nombre;
        this.listaVehiculos = new ArrayList<>();
    }
    // AQUÍ YA NO VA LA LLAVE DE CIERRE

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Vehiculo> getListaVehiculos() {
        return listaVehiculos;
    }

    public void setListaVehiculos(ArrayList<Vehiculo> listaVehiculos) {
        this.listaVehiculos = listaVehiculos;
    }

    public void registrarVehiculo(Vehiculo vehiculo){
        listaVehiculos.add(vehiculo);
    }

}