package Model;

public class Camion extends Vehiculo{
    private int cantidad_Ejes;
    private String rubro;
    private String patente;

    public Camion(String marca, String modelo, int anio, int cantidad_Ejes, String rubro,String patente) {
        super(marca, modelo, anio);
        this.cantidad_Ejes = cantidad_Ejes;
        this.rubro = rubro;
        this.patente=patente;
    }

    public Camion(int id, String marca, String modelo, int anio, int cantidad_Ejes, String rubro,String patente) {
        super(id, marca, modelo, anio);
        this.cantidad_Ejes = cantidad_Ejes;
        this.rubro = rubro;
        this.patente=patente;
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
        this.rubro = rubro;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        // Validar patente
        this.patente = patente;
    }

    public int getCostoBase(){
        return 7000;
    }


    @Override
    public String getTipo() {
        return "Camión";
    }

    @Override
    public int calcularPeaje(){
        int total=getCostoBase();
        total+=(300* cantidad_Ejes);
        if (rubro.equals("Agricola")){
            total+=1000;
        } else if (rubro.equals("Construccion")){
            total+=2000;
        }
        return total;
    }
}
