/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import java.sql.*;
import java.util.*;
import modelo.Recurso;
import Conexion.Conexion;

public class RecursoDB {
    
    public void insertar(Recurso r) throws SQLException {
        String sql = "INSERT INTO Recurso (nombre, tipo, id_tarea) VALUES (?, ?, ?)";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, r.getNombre());
            ps.setString(2, r.getTipo());
            ps.setInt(3, r.getIdTarea());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new SQLException("Error al insertar recurso", e);
        }
    }
    
    public List<Recurso> listarPorTarea(int idTarea) throws SQLException {
        List<Recurso> lista = new ArrayList<>();
        String sql = "SELECT * FROM Recurso WHERE id_tarea = ?";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idTarea);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Recurso r = new Recurso(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("tipo"),
                        rs.getInt("id")
                    );
                    lista.add(r);
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al listar recursos", e);
        }
        return lista;
    }
    
    public void actualizar(Recurso r) throws SQLException {
        String sql = "UPDATE Recurso SET nombre=?, tipo=?, id_tarea=? WHERE id=?";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, r.getNombre());
            ps.setString(2, r.getTipo());
            ps.setInt(3, r.getIdTarea());
            ps.setInt(4, r.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new SQLException("Error al actualizar recurso", e);
        }
    }
    
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM Recurso WHERE id=?";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new SQLException("Error al eliminar recurso", e);
        }
    }
}