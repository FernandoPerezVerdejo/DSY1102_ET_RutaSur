package Model;

public class Moto extends Vehiculo{
    private boolean tiene_Equpaje;
    private int cilindros;

    public Moto(String marca, String modelo, int anio, String patente, Conductor conductor, boolean tiene_Equpaje, int cilindros) {
        super(marca, modelo, anio, patente, conductor);
        this.tiene_Equpaje = tiene_Equpaje;
        this.cilindros = cilindros;
    }

    public Moto(int id, String marca, String modelo, int anio, String patente, boolean tiene_Equpaje, int cilindros) {
        super(id, marca, modelo, anio, patente);
        this.tiene_Equpaje = tiene_Equpaje;
        this.cilindros = cilindros;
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

    @Override
    public int getCostoBase(){
        return 800;
    }

    @Override
    public String getTipo() {
        return "Moto";
    }

    @Override
    public double calcularPeaje(){
        double total=getCostoBase();
        if (tiene_Equpaje){
            total+=1100;
        }
        if (cilindros>200){
            total+=800;
        }
        if (!tieneTag()){
            total = total*0.90;
        }
        return total;
    }
}
