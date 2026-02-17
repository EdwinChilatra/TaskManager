package org.example;

import org.example.exception.TareaNoEncontradaException;
import org.example.service.TareaService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        TareaService service = new TareaService();

        // 1️⃣ Agregar tareas
        service.agregarTarea(1, "Estudiar Java");
        service.agregarTarea(2, "Hacer ejercicio");
        System.out.println("Tareas creadas con éxito");

        // 2️⃣ Listar tareas
        System.out.println("\nListado de tareas:");
        service.listarTareas().forEach(System.out::println);

        // 3️⃣ Completar tarea
        try {
            service.completarTarea(1);
            System.out.println("\nTarea 1 marcada como completada");
        } catch (TareaNoEncontradaException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 4️⃣ Eliminar tarea
        try {
            service.eliminarTarea(1);
            System.out.println("\nTarea 1 eliminada correctamente");
        } catch (TareaNoEncontradaException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Mostrar final
        System.out.println("\nListado final:");
        service.listarTareas().forEach(System.out::println);

        // 5️⃣ Salida
        System.out.println("\nSistema finalizado correctamente");
    }
}
