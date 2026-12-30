package com.heineken.campanas.dao;

import com.heineken.campanas.conexion.ConexionBD;
import com.heineken.campanas.modelo.Campana;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CampanaDAO {

    // INSERTAR CAMPAÑA
    public void insertar(Campana campana) {

        String sql = """
            INSERT INTO campanas
            (nombre, marca, fecha_inicio, fecha_fin, presupuesto, estado)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, campana.getNombre());
            ps.setString(2, campana.getMarca());
            ps.setDate(3, java.sql.Date.valueOf(campana.getFechaInicio()));
            ps.setDate(4, java.sql.Date.valueOf(campana.getFechaFin()));
            ps.setBigDecimal(5, campana.getPresupuesto());
            ps.setString(6, campana.getEstado());

            ps.executeUpdate();

            System.out.println("Campaña registrada correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
        }
    }

    // CONSULTAR CAMPAÑAS
    public void consultar() {

        String sql = "SELECT * FROM campanas";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println("-----------------------------");
                System.out.println("ID: " + rs.getInt("id_campana"));
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Marca: " + rs.getString("marca"));
                System.out.println("Inicio: " + rs.getDate("fecha_inicio"));
                System.out.println("Fin: " + rs.getDate("fecha_fin"));
                System.out.println("Presupuesto: " + rs.getBigDecimal("presupuesto"));
                System.out.println("Estado: " + rs.getString("estado"));
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar: " + e.getMessage());
        }
    }

    // ACTUALIZAR CAMPAÑA
    public void actualizar(int id, String nuevoEstado) {

        String sql = "UPDATE campanas SET estado = ? WHERE id_campana = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, nuevoEstado);
            ps.setInt(2, id);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Campaña actualizada correctamente.");
            } else {
                System.out.println("No se encontró la campaña.");
            }

        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
        }
    }

    // ELIMINAR CAMPAÑA
    public void eliminar(int id) {

        String sql = "DELETE FROM campanas WHERE id_campana = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Campaña eliminada correctamente.");
            } else {
                System.out.println("No se encontró la campaña.");
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }
}