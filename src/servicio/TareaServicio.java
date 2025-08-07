/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

/**
 *
 * @author Frank
 */


import dao.TareaDB;
import java.util.List;
import modelo.Tarea;


public class TareaServicio {
    private TareaDB tareaDB;

    public TareaServicio() {
        this.tareaDB = new TareaDB();
    }

    public List<Tarea> obtenerTodasLasTareas() {
        return tareaDB.obtenerTodas();
    }

    public void actualizarTarea(Tarea tarea) {
        
    }

    public void crearTarea(Tarea tarea) {
    }

    public void eliminarTarea(int idTarea) {
    }

    public List<Tarea> obtenerTareasPorProyecto(int idProyecto) {
        return tareaDB.obtenerPorProyecto(idProyecto);
    }
}