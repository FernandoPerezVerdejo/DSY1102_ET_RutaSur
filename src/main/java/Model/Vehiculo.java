package Model;

public abstract class Vehiculo implements Tag {
    private int id;
    private String marca;
    private String modelo;
    private int anio;
    private String patente;
	private boolean tag;
    private Conductor conductor;


    protected Vehiculo(String marca, String modelo, int anio, String patente, Conductor conductor) {
        setMarca(marca);
        setModelo(modelo);
        setAnio(anio);
        setPatente(patente);
        setConductor(conductor);
        this.tag = false;
    }

    protected Vehiculo(int id, String marca, String modelo, int anio, String patente) {
        setId(id);
        setMarca(marca);
        setModelo(modelo);
        setAnio(anio);
        setPatente(patente);
        this.tag = false;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El identificador no puede ser negativo.");
        }
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.isBlank()) {
            throw new IllegalArgumentException("La Marca no puede estar vacía.");
        }
        this.marca = marca.trim();
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.isBlank()) {
            throw new IllegalArgumentException("El Modelo no puede estar vacío.");
        }
        this.modelo = modelo.trim();
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        if (patente == null || patente.isBlank()) {
            throw new IllegalArgumentException("La Patente no puede estar vacía.");
        }
        this.patente = patente.trim().toUpperCase();
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        if (anio > 1960 && anio <= 2026) {
            this.anio = anio;
        } else {
            throw new IllegalArgumentException("El año debe ser mayor a 1960 y menor o igual al año actual.");
        }
    }

    public Conductor getConductor() {
        return conductor;
    }

    public void setConductor(Conductor conductor) {
        if (conductor == null) {
            throw new IllegalArgumentException("El vehículo debe tener un conductor asignado.");
        }
        this.conductor = conductor;
    }

    @Override
    public boolean tieneTag() {
        return this.tag;
    }

    @Override
    public void activarTag(boolean tag) {
        this.tag = tag;
    }

    public abstract String getTipo();
    public abstract int getCostoBase();
    public abstract double calcularPeaje();
}