package Model;

public class Auto extends Vehiculo {
    private int cantidad_Puertas;
    private boolean tiene_Remolque;
    private String patente;

    public Auto(String marca, String modelo, int anio, int cantidad_Puertas, boolean tiene_Remolque, String patente) {
        super(marca, modelo, anio);
        this.cantidad_Puertas = cantidad_Puertas;
        this.tiene_Remolque = tiene_Remolque;
        this.patente = patente;
    }

    public Auto(int id, String marca, String modelo, int anio, int cantidad_Puertas, boolean tiene_Remolque, String patente) {
        super(id, marca, modelo, anio);
        this.cantidad_Puertas = cantidad_Puertas;
        this.tiene_Remolque = tiene_Remolque;
        this.patente = patente;
    }

    public int getCostoBase(){
        return 2700;
    }

    public int getCantidad_Puertas() {
        return cantidad_Puertas;
    }

    public void setCantidad_Puertas(int cantidad_Puertas) {
        if (cantidad_Puertas >= 2){
            this.cantidad_Puertas = cantidad_Puertas;
        }else{
            throw new IllegalArgumentException("La cantidad de puertas debe ser mayor o igual a 2");
        }

    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        // Validar patente
        this.patente = patente;
    }

    public boolean isTiene_Remolque() {
        return tiene_Remolque;
    }

    public void setTiene_Remolque(boolean tiene_Remolque) {
        this.tiene_Remolque = tiene_Remolque;
    }

    @Override
    public String getTipo() {
        return "Auto";
    }

    @Override
    public int calcularPeaje(){
        int total=getCostoBase();
        total+=(100*cantidad_Puertas);
        if (tiene_Remolque){
            total+=1000;
        }
        return total;
    }

}
