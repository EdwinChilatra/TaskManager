package org.example.service;

import org.example.exception.TareaNoEncontradaException;
import org.example.model.Tarea;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import java.util.ArrayList;
import java.util.List;

public class TareaService {

    private static final Logger log = LoggerFactory.getLogger(TareaService.class);

    private List<Tarea> tareas = new ArrayList<>();

    public void agregarTarea(int id, String descripcion){
        tareas.add(new Tarea(id, descripcion));
        log.info("Tarea Agregada con ID: {}", id);
    }

    public List<Tarea> listarTareas(){
        return tareas;
    }

    public void completarTarea(int id) {
        log.debug("Intentando completar tarea ID: {}", id);
        Tarea tarea = buscarPorId(id);
        tarea.completar();
        log.info("Tarea completada con ID: {}", id);
    }

    public void eliminarTarea(int id) {
        log.debug("Intentando eliminar tarea ID: {}", id);
        Tarea tarea = buscarPorId(id);
        tareas.remove(tarea);
        log.info("Tarea eliminada con ID: {}", id);
    }

    private Tarea buscarPorId(int id) {

        return tareas.stream()
                .filter(t -> t.getId() == id)
                .findFirst()
                .orElseThrow(() -> {
                    log.error("No se encontró tarea con ID: {}", id);
                    return new TareaNoEncontradaException(
                            "No existe tarea con ID: " + id);
                });
    }

}
