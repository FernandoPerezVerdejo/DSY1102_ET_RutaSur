package Model;

public class Moto extends Vehiculo{
    private boolean tiene_Equpaje;
    private int cilindros;
    private String patente;

    public Moto(String marca, String modelo, int anio, boolean tiene_Equpaje, int cilindros,String patente) {
        super(marca, modelo, anio);
        this.tiene_Equpaje = tiene_Equpaje;
        this.cilindros = cilindros;
        this.patente = patente;
    }

    public Moto(int id, String marca, String modelo, int anio, boolean tiene_Equpaje, int cilindros,String patente) {
        super(id, marca, modelo, anio);
        this.tiene_Equpaje = tiene_Equpaje;
        this.cilindros = cilindros;
        this.patente = patente;
    }

    public boolean isTiene_Equpaje() {
        return tiene_Equpaje;
    }

    public void setTiene_Equpaje(boolean tiene_Equpaje) {
        this.tiene_Equpaje = tiene_Equpaje;
    }

    public int getCilindros() {
        return cilindros;
    }

    public void setCilindros(int cilindros) {
        if (cilindros >= 50){
            this.cilindros = cilindros;
        }else {
            throw new IllegalArgumentException("La cantidad de cc debe ser mayor o igual a 50");
        }
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public int getCostoBase(){
        return 800;
    }

    @Override
    public String getTipo() {
        return "Moto";
    }

    @Override
    public int calcularPeaje(){
        int total=getCostoBase();
        if (tiene_Equpaje){
            total+=1100;
        }
        if (cilindros>200){
            total+=800;
        }
        return total;
    }
}
