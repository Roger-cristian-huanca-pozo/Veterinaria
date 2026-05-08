package veterinaria.demo.domain.ports.out;

import veterinaria.demo.domain.Task;
import java.util.List;

public interface TaskRepositoryPort {
    Task save(Task task);
    List<Task> findAll();
}