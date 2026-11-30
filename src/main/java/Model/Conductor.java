package Model;

public class Conductor {
    private int rut;
    private String dv;
    private String nombre;
    private String apellido;
    private int telefono;

    public Conductor(int rut, String dv, String nombre, String apellido, int telefono) {
        setRut(rut);
        setDv(dv);
        setNombre(nombre);
        setApellido(apellido);
        setTelefono(telefono);
    }

    public int getRut() {
        return rut;
    }

    public void setRut(int rut) {
        if (String.valueOf(rut).length() != 8) {
            throw new IllegalArgumentException("El RUT debe tener 8 dígitos (sin puntos, sin DV y sin guión).");
        }
        this.rut = rut;
    }

    public String getDv() {
        return dv;
    }

    public void setDv(String dv) {
        if (dv == null || dv.trim().length() != 1) {
            throw new IllegalArgumentException("El dígito verificador debe ser de 1 carácter o número.");
        }
        this.dv = dv.trim().toUpperCase();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank() || nombre.trim().length() > 20) {
            throw new IllegalArgumentException("El nombre es obligatorio y debe tener máximo 20 caracteres.");
        }
        this.nombre = nombre.trim();
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        if (apellido == null || apellido.isBlank() || apellido.trim().length() > 20) {
            throw new IllegalArgumentException("El apellido es obligatorio y debe tener máximo 20 caracteres.");
        }
        this.apellido = apellido.trim();
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        if (String.valueOf(telefono).length() != 9) {
            throw new IllegalArgumentException("El teléfono de contacto debe tener 9 dígitos.");
        }
        this.telefono = telefono;
    }
}