package org.example.service;
import org.example.exception.TareaNoEncontradaException;
import org.example.model.Tarea;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TareaServiceTest {

    private TareaService service;

    @BeforeEach
    void setUp() {
        service = new TareaService();
    }

    @Test
    void deberiaAgregarTareaCorrectamente() {

        service.agregarTarea(1, "Estudiar Java");

        List<Tarea> tareas = service.listarTareas();

        assertEquals(1, tareas.size());
        assertEquals(1, tareas.get(0).getId());
    }

    @Test
    void deberiaCompletarTarea() {

        service.agregarTarea(1, "Estudiar Java");

        service.completarTarea(1);

        Tarea tarea = service.listarTareas().get(0);

        assertTrue(tarea.isCompletada());
    }

    @Test
    void deberiaEliminarTarea() {

        service.agregarTarea(1, "Estudiar Java");

        service.eliminarTarea(1);

        assertTrue(service.listarTareas().isEmpty());
    }

    @Test
    void deberiaLanzarExcepcionCuandoNoExisteTarea() {

        assertThrows(TareaNoEncontradaException.class, () -> {
            service.eliminarTarea(1);
        });
    }
}
