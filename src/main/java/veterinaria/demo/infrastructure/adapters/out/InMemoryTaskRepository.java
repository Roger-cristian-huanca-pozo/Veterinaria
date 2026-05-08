package veterinaria.demo.infrastructure.adapters.out;

import veterinaria.demo.domain.Task;
import veterinaria.demo.domain.ports.out.TaskRepositoryPort;
import java.util.ArrayList;
import java.util.List;

public class InMemoryTaskRepository implements TaskRepositoryPort {
    private List<Task> tareas = new ArrayList<>();
    
    @Override
    public Task save(Task task) {
        tareas.add(task);
        System.out.println("Guardado en memoria: " + task.getNombre());
        return task;
    }
    
    @Override
    public List<Task> findAll() {
        return new ArrayList<>(tareas);
    }
}