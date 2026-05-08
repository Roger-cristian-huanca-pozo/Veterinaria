package veterinaria.demo.infrastructure.adapters.out;

import veterinaria.demo.domain.Task;
import veterinaria.demo.domain.ports.out.TaskRepositoryPort;
import java.util.ArrayList;
import java.util.List;

public class ConsoleLogTaskRepository implements TaskRepositoryPort {
    private List<Task> tareas = new ArrayList<>();
    
    @Override
    public Task save(Task task) {
        System.out.println("Guardando tarea: " + task.getNombre());
        tareas.add(task);
        return task;
    }
    
    @Override
    public List<Task> findAll() {
        return new ArrayList<>(tareas);
    }
}