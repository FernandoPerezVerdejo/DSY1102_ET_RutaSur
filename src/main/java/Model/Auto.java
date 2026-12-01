package Model;

public class Auto extends Vehiculo {
    private int cantidad_Puertas;
    private boolean tiene_Remolque;

    public Auto(String marca, String modelo, int anio, String patente, Conductor conductor, int cantidad_Puertas, boolean tiene_Remolque) {
        super(marca, modelo, anio, patente, conductor);
        this.cantidad_Puertas = cantidad_Puertas;
        this.tiene_Remolque = tiene_Remolque;
    }

    public Auto(int id, String marca, String modelo, int anio, String patente, int cantidad_Puertas, boolean tiene_Remolque) {
        super(id, marca, modelo, anio, patente);
        this.cantidad_Puertas = cantidad_Puertas;
        this.tiene_Remolque = tiene_Remolque;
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

    public boolean isTiene_Remolque() {
        return tiene_Remolque;
    }

    public void setTiene_Remolque(boolean tiene_Remolque) {
        this.tiene_Remolque = tiene_Remolque;
    }

    @Override
    public int getCostoBase(){
        return 2700;
    }

    @Override
    public String getTipo() {
        return "Auto";
    }

    @Override
    public double calcularPeaje(){
        double total=getCostoBase();
        total+=(100*cantidad_Puertas);
        if (tiene_Remolque){
            total+=1000;
        }
        if (!tieneTag()){
            total = total*0.90;
        }
        return total;
    }

}
