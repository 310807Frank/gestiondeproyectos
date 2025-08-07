/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import Conexion.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import modelo.Proyecto;

public class ProyectoDB {

    public List<Proyecto> listarProyectos() throws Exception {
        List<Proyecto> lista = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = Conexion.getConexion();
            String sql = "SELECT id, nombre, descripcion, fecha_inicio, fecha_fin FROM Proyecto";
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Proyecto p = new Proyecto();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setFecha_inicio(rs.getDate("fecha_inicio"));
                p.setFecha_fin(rs.getDate("fecha_fin"));
                lista.add(p);
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        }

        return lista;
    }

    public boolean agregarProyecto(Proyecto proyecto) throws Exception {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = Conexion.getConexion();
            String sql = "INSERT INTO Proyecto (nombre, descripcion, fecha_inicio, fecha_fin) VALUES (?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, proyecto.getNombre());
            pstmt.setString(2, proyecto.getDescripcion());
            pstmt.setDate(3, new java.sql.Date(proyecto.getFecha_inicio().getTime()));
            pstmt.setDate(4, new java.sql.Date(proyecto.getFecha_fin().getTime()));

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } finally {
            if (pstmt != null) pstmt.close();
            if (conn != null) conn.close();
        }
    }

    public boolean actualizarProyecto(Proyecto proyecto) throws Exception {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = Conexion.getConexion();
            String sql = "UPDATE Proyecto SET nombre = ?, descripcion = ?, fecha_inicio = ?, fecha_fin = ? WHERE id = ?";
            pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, proyecto.getNombre());
            pstmt.setString(2, proyecto.getDescripcion());
            pstmt.setDate(3, new java.sql.Date(proyecto.getFecha_inicio().getTime()));
            pstmt.setDate(4, new java.sql.Date(proyecto.getFecha_fin().getTime()));
            pstmt.setInt(5, proyecto.getId());

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } finally {
            if (pstmt != null) pstmt.close();
            if (conn != null) conn.close();
        }
    }

    public boolean eliminarProyecto(int idProyecto) throws Exception {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = Conexion.getConexion();
            String sql = "DELETE FROM Proyecto WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idProyecto);

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } finally {
            if (pstmt != null) pstmt.close();
            if (conn != null) conn.close();
        }
    }

    public Proyecto obtenerProyectoPorId(int id) throws Exception {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = Conexion.getConexion();
            String sql = "SELECT id, nombre, descripcion, fecha_inicio, fecha_fin FROM Proyecto WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                Proyecto p = new Proyecto();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setFecha_inicio(rs.getDate("fecha_inicio"));
                p.setFecha_fin(rs.getDate("fecha_fin"));
                return p;
            }

        } finally {
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
            if (conn != null) conn.close();
        }

        return null;
    }

    public boolean eliminar(int idProyecto) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public boolean insertar(Proyecto proyecto) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public boolean actualizar(Proyecto proyecto) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public List<Proyecto> obtenerTodos() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}