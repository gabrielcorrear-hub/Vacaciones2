public  abstract class Vehiculo {
    private String placa;
    private String marca;
    private double precioBase;
    private EstadoVehiculo estadoVehiculo;

    public Vehiculo(String placa, String marca, double precioBase) {
        this.placa = placa;
        this.marca = marca;
        this.precioBase = precioBase;
        this.estadoVehiculo = EstadoVehiculo.DISPONIBLE;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public EstadoVehiculo getEstadoVehiculo() {
        return estadoVehiculo;
    }

    public void setEstadoVehiculo(EstadoVehiculo estadoVehiculo) {
        this.estadoVehiculo = estadoVehiculo;
    }
    public abstract double calcularAlquiler(int dias);
    }
