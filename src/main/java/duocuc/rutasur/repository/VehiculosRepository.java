package duocuc.rutasur.repository;

import Model.*;
import duocuc.rutasur.conexion.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculosRepository {

    public List<Vehiculo> obtenerDatos() throws  SQLException{
        List<Vehiculo> vehiculos = new ArrayList<>();

        String sql = "SELECT * FROM vehiculo";

        try (Connection conexion = ConexionBD.getConnection();
            Statement sentencia = conexion.createStatement();
            ResultSet resultado = sentencia.executeQuery(sql)){

            while (resultado.next()){
                int id = resultado.getInt("id");
                String patente = resultado.getString("patente");
                String marca = resultado.getString("marca");
                String modelo = resultado.getString("modelo");
                int anio = resultado.getInt("anio");
                boolean tag = resultado.getBoolean("tag");

                if (resultado.getInt("id_tipo") == 1 ){

                    int cantidadPuertas = resultado.getInt("cantidad_puertas");
                    boolean tieneRemolque = resultado.getBoolean("tiene_remolque");
                    Auto auto = new Auto (id,marca,modelo,anio,patente,cantidadPuertas,tieneRemolque);
                    auto.activarTag(tag);
                    vehiculos.add(auto);

                } else if (resultado.getInt("id_tipo") == 2 ) {
                    boolean tieneEquipaje = resultado.getBoolean("tiene_equipaje");
                    int cc = resultado.getInt("cilindros");

                    Moto moto = new Moto(id,marca,modelo,anio,patente,tieneEquipaje,cc);
                    moto.activarTag(tag);
                    vehiculos.add(moto);

                } else if (resultado.getInt("id_tipo") == 3 ) {
                    int cantidadEjes = resultado.getInt("cantidad_ejes");
                    String rubro = resultado.getString("rubro");

                    Camion camion = new Camion(id,marca,modelo,anio,patente,cantidadEjes,rubro);
                    camion.activarTag(tag);
                    vehiculos.add(camion);

                }
            }
        }
        return vehiculos;
    }

    public void guardar(Conductor conductor, Vehiculo vehiculo) throws SQLException {

        int idTipo;
        int limitePorTipo;
        String nombreTipo;

        if (vehiculo instanceof Auto) {
            idTipo = 1;
            limitePorTipo = 10;
            nombreTipo = "autos";
        } else if (vehiculo instanceof Moto) {
            idTipo = 2;
            limitePorTipo = 6;
            nombreTipo = "motos";
        } else if (vehiculo instanceof Camion) {
            idTipo = 3;
            limitePorTipo = 3;
            nombreTipo = "camiones";
        } else {
            throw new IllegalArgumentException("Tipo de Vehículo no válido");
        }

        String sqlContarPorConductor = "SELECT COUNT(*) FROM vehiculo WHERE rut_conductor = ?";
        String sqlContarPorTipo = "SELECT COUNT(*) FROM vehiculo WHERE id_tipo = ?";

        String sqlConductor = "INSERT IGNORE INTO conductor (rut, dv, nombre, apellido, telefono) " +
                "VALUES (?, ?, ?, ?, ?)";

        String sqlVehiculo = "INSERT INTO vehiculo " +
                "(id_tipo, rut_conductor, patente, marca, modelo, anio, " +
                "cantidad_puertas, tiene_remolque, tiene_equipaje, cilindros, " +
                "cantidad_ejes, rubro, tag) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.getConnection()) {

            try (PreparedStatement psCountConductor = conexion.prepareStatement(sqlContarPorConductor)) {
                psCountConductor.setInt(1, conductor.getRut());
                try (ResultSet rs = psCountConductor.executeQuery()) {
                    if (rs.next() && rs.getInt(1) >= 3) {
                        throw new IllegalArgumentException("El conductor con RUT " + conductor.getRut() +
                                " ya alcanzó el máximo permitido de 3 vehículos.");
                    }
                }
            }

            try (PreparedStatement psCountTipo = conexion.prepareStatement(sqlContarPorTipo)) {
                psCountTipo.setInt(1, idTipo);
                try (ResultSet rs = psCountTipo.executeQuery()) {
                    if (rs.next() && rs.getInt(1) >= limitePorTipo) {
                        throw new IllegalArgumentException("Se alcanzó el límite máximo de " +
                                limitePorTipo + " " + nombreTipo + " registrados.");
                    }
                }
            }

            try (PreparedStatement sentenciaConductor = conexion.prepareStatement(sqlConductor)) {
                sentenciaConductor.setInt(1, conductor.getRut());
                sentenciaConductor.setString(2, conductor.getDv());
                sentenciaConductor.setString(3, conductor.getNombre());
                sentenciaConductor.setString(4, conductor.getApellido());
                sentenciaConductor.setInt(5, conductor.getTelefono());

                sentenciaConductor.executeUpdate();
            }

            try (PreparedStatement sentenciaVehiculo = conexion.prepareStatement(sqlVehiculo)) {
                sentenciaVehiculo.setInt(1, idTipo);
                sentenciaVehiculo.setInt(2, conductor.getRut());
                sentenciaVehiculo.setString(3, vehiculo.getPatente());
                sentenciaVehiculo.setString(4, vehiculo.getMarca());
                sentenciaVehiculo.setString(5, vehiculo.getModelo());
                sentenciaVehiculo.setInt(6, vehiculo.getAnio());
                sentenciaVehiculo.setBoolean(13, vehiculo.tieneTag());

                if (vehiculo instanceof Auto) {
                    sentenciaVehiculo.setInt(7, ((Auto) vehiculo).getCantidad_Puertas());
                    sentenciaVehiculo.setBoolean(8, ((Auto) vehiculo).isTiene_Remolque());
                    sentenciaVehiculo.setNull(9, Types.BOOLEAN);
                    sentenciaVehiculo.setNull(10, Types.INTEGER);
                    sentenciaVehiculo.setNull(11, Types.INTEGER);
                    sentenciaVehiculo.setNull(12, Types.VARCHAR);
                } else if (vehiculo instanceof Moto) {
                    sentenciaVehiculo.setNull(7, Types.INTEGER);
                    sentenciaVehiculo.setNull(8, Types.BOOLEAN);
                    sentenciaVehiculo.setBoolean(9, ((Moto) vehiculo).isTiene_Equpaje());
                    sentenciaVehiculo.setInt(10, ((Moto) vehiculo).getCilindros());
                    sentenciaVehiculo.setNull(11, Types.INTEGER);
                    sentenciaVehiculo.setNull(12, Types.VARCHAR);
                } else if (vehiculo instanceof Camion) {
                    sentenciaVehiculo.setNull(7, Types.INTEGER);
                    sentenciaVehiculo.setNull(8, Types.BOOLEAN);
                    sentenciaVehiculo.setNull(9, Types.BOOLEAN);
                    sentenciaVehiculo.setNull(10, Types.INTEGER);
                    sentenciaVehiculo.setInt(11, ((Camion) vehiculo).getCantidad_Ejes());
                    sentenciaVehiculo.setString(12, ((Camion) vehiculo).getRubro());
                }

                sentenciaVehiculo.executeUpdate();
            }
        }
    }

    public void eliminar(int id) throws SQLException{

        String sql = "DELETE FROM vehiculo Where id = ?";

        try (Connection conexion = ConexionBD.getConnection();
            PreparedStatement sentencia = conexion.prepareStatement(sql)){

            sentencia.setInt(1,id);
            sentencia.executeUpdate();
        }
    }

    public void actualizar(Vehiculo vehiculo) throws SQLException {

        String sqlVehiculo = "UPDATE vehiculo SET " +
                "patente = ?, marca = ?, modelo = ?, anio = ?, tag = ?, " +
                "cantidad_puertas = ?, tiene_remolque = ?, tiene_equipaje = ?, " +
                "cilindros = ?, cantidad_ejes = ?, rubro = ? " +
                "WHERE id = ?";

        try (Connection cnx = ConexionBD.getConnection();
             PreparedStatement sentencia = cnx.prepareStatement(sqlVehiculo)) {

            // Atributos de la clase padre Vehiculo
            sentencia.setString(1, vehiculo.getPatente());
            sentencia.setString(2, vehiculo.getMarca());
            sentencia.setString(3, vehiculo.getModelo());
            sentencia.setInt(4, vehiculo.getAnio());
            sentencia.setBoolean(5, vehiculo.tieneTag());

            if (vehiculo instanceof Auto) {

                sentencia.setInt(6, ((Auto) vehiculo).getCantidad_Puertas());
                sentencia.setBoolean(7, ((Auto) vehiculo).isTiene_Remolque() );
                sentencia.setNull(8, Types.BOOLEAN);
                sentencia.setNull(9, Types.INTEGER);
                sentencia.setNull(10, Types.INTEGER);
                sentencia.setNull(11, Types.VARCHAR);

            } else if (vehiculo instanceof Moto) {

                sentencia.setNull(6, Types.INTEGER);
                sentencia.setNull(7, Types.BOOLEAN);
                sentencia.setBoolean(8, ((Moto) vehiculo).isTiene_Equpaje());
                sentencia.setInt(9, ((Moto) vehiculo).getCilindros());
                sentencia.setNull(10, Types.INTEGER);
                sentencia.setNull(11, Types.VARCHAR);

            } else if (vehiculo instanceof Camion) {

                sentencia.setNull(6, Types.INTEGER);
                sentencia.setNull(7, Types.BOOLEAN);
                sentencia.setNull(8, Types.BOOLEAN);
                sentencia.setNull(9, Types.INTEGER);
                sentencia.setInt(10, ((Camion) vehiculo).getCantidad_Ejes());
                sentencia.setString(11, ((Camion) vehiculo).getRubro());

            } else {
                throw new IllegalArgumentException("Tipo de vehículo no válido.");
            }

            // Id del vehiculo a actualizar
            sentencia.setInt(12, vehiculo.getId());

            sentencia.executeUpdate();
        }
    }

}
