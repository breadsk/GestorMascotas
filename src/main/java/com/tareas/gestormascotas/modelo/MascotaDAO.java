package com.tareas.gestormascotas.modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MascotaDAO {

    //Metodo simple para guardar un perro
    public boolean guardarPerro(Perro perro){
        String sql = "INSERT INTO mascotas(tipo,nombre,edad,atributo_extra) VALUES(?,?,?,?)";

        //El try-with-resources cierra la conexion automaticamente<-Ver esto
        try(Connection con = ConexionDB.conectar();
        PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,"Perro");
            ps.setString(2,perro.getNombre());
            ps.setInt(3,perro.getEdad());
            ps.setString(4,perro.getRaza());

            ps.executeUpdate();
            return true;
        } catch(SQLException e){
            System.out.println("Error al guardar: "+ e.getMessage());
            return false;
        }

    }

}
