package veterinaria.demo.domain.services;

import veterinaria.demo.domain.Task;
import veterinaria.demo.domain.ports.in.CreateTaskUseCase;
import veterinaria.demo.domain.ports.out.TaskRepositoryPort;

public class TaskService implements CreateTaskUseCase {
    private final TaskRepositoryPort repository;
    
    public TaskService(TaskRepositoryPort repository) {
        this.repository = repository;
    }
    
    @Override
    public Task createTask(String title) {
        Task task = new Task(title);
        return repository.save(task);
    }
}