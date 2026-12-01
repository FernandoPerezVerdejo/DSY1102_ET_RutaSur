package Model;

public class Camion extends Vehiculo{
    private int cantidad_Ejes;
    private String rubro;

    public Camion(String marca, String modelo, int anio, String patente, Conductor conductor, int cantidad_Ejes, String rubro) {
        super(marca, modelo, anio, patente, conductor);
        this.cantidad_Ejes = cantidad_Ejes;
        this.rubro = rubro;
    }

    public Camion(int id, String marca, String modelo, int anio, String patente, int cantidad_Ejes, String rubro) {
        super(id, marca, modelo, anio, patente);
        this.cantidad_Ejes = cantidad_Ejes;
        this.rubro = rubro;
    }

    public int getCantidad_Ejes() {
        return cantidad_Ejes;
    }

    public void setCantidad_Ejes(int cantidad_Ejes) {
        if(cantidad_Ejes >= 2){
            this.cantidad_Ejes = cantidad_Ejes;
        }else {
            throw new IllegalArgumentException("La cantidad de ejes debe ser mayor o igual a 2");
        }
    }

    public String getRubro() {
        return rubro;
    }

    public void setRubro(String rubro) {
        if (rubro == null){
            throw new IllegalArgumentException("Elija el tipo de rubro");
        }else {
            this.rubro = rubro;
        }
    }

    @Override
    public int getCostoBase(){
        return 7000;
    }

    @Override
    public String getTipo() {
        return "Camión";
    }

    @Override
    public double calcularPeaje(){
        double total=getCostoBase();
        total+=(300* cantidad_Ejes);
        if (rubro.equals("Agrícola")){
            total+=1000;
        } else if (rubro.equals("Construcción")){
            total+=2000;
        }
        if (!tieneTag()){
            total = total*0.90;
        }
        return total;
    }
}
