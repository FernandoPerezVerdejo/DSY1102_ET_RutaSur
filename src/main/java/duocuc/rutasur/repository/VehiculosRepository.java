package duocuc.rutasur.repository;

import Model.*;
import duocuc.rutasur.conexion.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;

public class VehiculosRepository {

    public void guardar(Conductor conductor, Vehiculo vehiculo) throws SQLException{

        String sqlConductor = "INSERT INTO conductor VALUES (?,?,?,?,?)";

        String sqlVehiculo = "INSERT into vehiculo "+
                "(id_tipo,rut_conductor,patente,marca,modelo,anio," +
                "cantidad_puertas,tiene_remolque,tiene_equipaje,cilindros,"+
                "cantidad_ejes,rubro,tag)"+
                "VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try (Connection conexion = ConexionBD.getConnection()){
            //Insertar conductor en la base de datos
            try (PreparedStatement sentenciaConductor = conexion.prepareStatement(sqlConductor)){

                sentenciaConductor.setInt(1,conductor.getRut());
                sentenciaConductor.setString(2,conductor.getDv());
                sentenciaConductor.setString(3,conductor.getNombre());
                sentenciaConductor.setString(4,conductor.getApellido());
                sentenciaConductor.setInt(5,conductor.getTelefono());

                sentenciaConductor.executeUpdate();

                try (PreparedStatement sentenciaVehiculo = conexion.prepareStatement(sqlVehiculo)) {
                    //Datos comunes de los vehiculos
                    sentenciaVehiculo.setInt(2,conductor.getRut());
                    sentenciaVehiculo.setString(3,vehiculo.getPatente());
                    sentenciaVehiculo.setString(4,vehiculo.getMarca());
                    sentenciaVehiculo.setString(5,vehiculo.getModelo());
                    sentenciaVehiculo.setInt(6,vehiculo.getAnio());
                    sentenciaVehiculo.setBoolean(13,vehiculo.tieneTag());

                    if (vehiculo instanceof Auto){
                        //datos de Auto
                        sentenciaVehiculo.setInt(1,1);
                        sentenciaVehiculo.setInt(7,((Auto) vehiculo).getCantidad_Puertas());
                        sentenciaVehiculo.setBoolean(8,((Auto) vehiculo).isTiene_Remolque());
                        sentenciaVehiculo.setNull(9, Types.BOOLEAN);
                        sentenciaVehiculo.setNull(10,Types.INTEGER);
                        sentenciaVehiculo.setNull(11,Types.INTEGER);
                        sentenciaVehiculo.setNull(12,Types.VARCHAR);
                    } else if (vehiculo instanceof Moto) {
                        sentenciaVehiculo.setInt(1,2);
                        sentenciaVehiculo.setNull(7,Types.INTEGER);
                        sentenciaVehiculo.setNull(8,Types.BOOLEAN);
                        sentenciaVehiculo.setBoolean(9,((Moto) vehiculo).isTiene_Equpaje());
                        sentenciaVehiculo.setInt(10,((Moto) vehiculo).getCilindros());
                        sentenciaVehiculo.setNull(11,Types.INTEGER);
                        sentenciaVehiculo.setNull(12,Types.VARCHAR);
                    } else if (vehiculo instanceof Camion) {
                        sentenciaVehiculo.setInt(1,3);
                        sentenciaVehiculo.setNull(7,Types.INTEGER);
                        sentenciaVehiculo.setNull(8,Types.BOOLEAN);
                        sentenciaVehiculo.setNull(9,Types.BOOLEAN);
                        sentenciaVehiculo.setNull(10,Types.INTEGER);
                        sentenciaVehiculo.setInt(11,((Camion) vehiculo).getCantidad_Ejes());
                        sentenciaVehiculo.setString(12, ((Camion) vehiculo).getRubro());
                    }else {
                        throw new IllegalArgumentException("Tipo de Vehículo no válido");
                    }
                sentenciaVehiculo.executeUpdate();
                }
            }
        }
    }
}
