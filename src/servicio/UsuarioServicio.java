/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

/**
 *
 * @author Frank
 */


import java.sql.SQLException;
import java.util.List;
import dao.UsuarioDB;
import modelo.Usuario;

public class UsuarioServicio {
    private final UsuarioDB usuarioDB = new UsuarioDB();

    public void crearUsuario(Usuario u) throws SQLException {
        usuarioDB.insertar(u);
    }

    public List<Usuario> listarUsuarios() throws SQLException {
        return usuarioDB.listar();
    }

    public void actualizarUsuario(Usuario u) throws SQLException {
        usuarioDB.actualizar(u);
    }

    public void eliminarUsuario(int id) throws SQLException {
        usuarioDB.eliminar(id);
    }
}