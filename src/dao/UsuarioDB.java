/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import java.sql.*;
import java.util.*;
import modelo.Usuario;
import Conexion.Conexion;

public class UsuarioDB {
    
    public void insertar(Usuario u) throws SQLException {
        String sql = "INSERT INTO Usuario (nombre, correo, rol) VALUES (?, ?, ?)";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCorreo());
            ps.setString(3, u.getRol());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new SQLException("Error al insertar usuario", e);
        }
    }
    
    public List<Usuario> listar() throws SQLException {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM Usuario";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Usuario u = new Usuario(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("correo"),
                    rs.getString("rol")
                );
                lista.add(u);
            }
        } catch (Exception e) {
            throw new SQLException("Error al listar usuarios", e);
        }
        return lista;
    }
    
    public Usuario obtenerPorId(int id) throws SQLException {
        String sql = "SELECT * FROM Usuario WHERE id = ?";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("rol")
                    );
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al obtener usuario por ID", e);
        }
        return null;
    }
    
    public Usuario obtenerPorCorreo(String correo) throws SQLException {
        String sql = "SELECT * FROM Usuario WHERE correo = ?";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("rol")
                    );
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al obtener usuario por correo", e);
        }
        return null;
    }
    
    public List<Usuario> listarPorRol(String rol) throws SQLException {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM Usuario WHERE rol = ?";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, rol);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Usuario u = new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("rol")
                    );
                    lista.add(u);
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al listar usuarios por rol", e);
        }
        return lista;
    }
    
    public boolean existeCorreo(String correo) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Usuario WHERE correo = ?";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al verificar existencia de correo", e);
        }
        return false;
    }
    
    public void actualizar(Usuario u) throws SQLException {
        String sql = "UPDATE Usuario SET nombre=?, correo=?, rol=? WHERE id=?";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCorreo());
            ps.setString(3, u.getRol());
            ps.setInt(4, u.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new SQLException("Error al actualizar usuario", e);
        }
    }
    
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM Usuario WHERE id=?";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new SQLException("Error al eliminar usuario", e);
        }
    }
}