/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;



import dao.ProyectoDB;
import java.util.List;
import modelo.Proyecto;


public class ProyectoServicio {
    private ProyectoDB proyectoDB;

    public ProyectoServicio() {
        this.proyectoDB = new ProyectoDB();
    }

    public List<Proyecto> obtenerTodosLosProyectos() {
        return proyectoDB.obtenerTodos();
    }

    public boolean actualizarProyecto(Proyecto proyecto) {
        return proyectoDB.actualizar(proyecto);
    }

    public boolean crearProyecto(Proyecto proyecto) {
        return proyectoDB.insertar(proyecto);
    }

    public boolean eliminarProyecto(int idProyecto) {
        return proyectoDB.eliminar(idProyecto);
    }
}