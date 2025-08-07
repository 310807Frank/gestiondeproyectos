/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import java.sql.*;
import java.util.*;
import modelo.Tarea;
import Conexion.Conexion;

public class TareaDB {
    
    public void insertar(Tarea t) throws SQLException {
        String sql = "INSERT INTO Tarea (titulo, estado, id_proyecto, id_usuario) VALUES (?, ?, ?, ?)";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, t.getTitulo());
            ps.setString(2, t.getEstado());
            ps.setInt(3, t.getIdProyecto());
            ps.setInt(4, t.getIdUsuario());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new SQLException("Error al insertar tarea", e);
        }
    }
    
    public List<Tarea> listar() throws SQLException {
        List<Tarea> lista = new ArrayList<>();
        String sql = "SELECT * FROM Tarea";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Tarea t = new Tarea(
                    rs.getInt("id"),
                    rs.getString("titulo"),
                    rs.getString("estado"),
                    rs.getInt("id_proyecto"),
                    rs.getInt("id_usuario")
                );
                lista.add(t);
            }
        } catch (Exception e) {
            throw new SQLException("Error al listar tareas", e);
        }
        return lista;
    }
    
    public List<Tarea> listarPorProyecto(int idProyecto) throws SQLException {
        List<Tarea> lista = new ArrayList<>();
        String sql = "SELECT * FROM Tarea WHERE id_proyecto = ?";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idProyecto);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Tarea t = new Tarea(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("estado"),
                        rs.getInt("id_proyecto"),
                        rs.getInt("id_usuario")
                    );
                    lista.add(t);
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al listar tareas por proyecto", e);
        }
        return lista;
    }
    
    public List<Tarea> listarPorUsuario(int idUsuario) throws SQLException {
        List<Tarea> lista = new ArrayList<>();
        String sql = "SELECT * FROM Tarea WHERE id_usuario = ?";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Tarea t = new Tarea(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("estado"),
                        rs.getInt("id_proyecto"),
                        rs.getInt("id_usuario")
                    );
                    lista.add(t);
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al listar tareas por usuario", e);
        }
        return lista;
    }
    
    public Tarea obtenerPorId(int id) throws SQLException {
        String sql = "SELECT * FROM Tarea WHERE id = ?";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Tarea(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("estado"),
                        rs.getInt("id_proyecto"),
                        rs.getInt("id_usuario")
                    );
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al obtener tarea por ID", e);
        }
        return null;
    }
    
    public void actualizar(Tarea t) throws SQLException {
        String sql = "UPDATE Tarea SET titulo=?, estado=?, id_proyecto=?, id_usuario=? WHERE id=?";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, t.getTitulo());
            ps.setString(2, t.getEstado());
            ps.setInt(3, t.getIdProyecto());
            ps.setInt(4, t.getIdUsuario());
            ps.setInt(5, t.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new SQLException("Error al actualizar tarea", e);
        }
    }
    
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM Tarea WHERE id=?";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new SQLException("Error al eliminar tarea", e);
        }
    }

    public List<Tarea> obtenerPorProyecto(int idProyecto) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public List<Tarea> obtenerTodas() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}