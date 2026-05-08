package veterinaria.demo.domain.ports.in;

import veterinaria.demo.domain.Task;

public interface CreateTaskUseCase {
    Task createTask(String title);
}