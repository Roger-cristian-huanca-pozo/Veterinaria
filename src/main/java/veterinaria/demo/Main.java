package veterinaria.demo;

import veterinaria.demo.domain.Task;
import veterinaria.demo.domain.ports.in.CreateTaskUseCase;
import veterinaria.demo.domain.ports.out.TaskRepositoryPort;
import veterinaria.demo.domain.services.TaskService;
import veterinaria.demo.infrastructure.adapters.out.InMemoryTaskRepository;

public class Main {
    public static void main(String[] args) {
        TaskRepositoryPort repository = new InMemoryTaskRepository();
        CreateTaskUseCase taskService = new TaskService(repository);
        
        Task tarea1 = taskService.createTask("Revisar mascotas");
        Task tarea2 = taskService.createTask("Agendar consulta");
        Task tarea3 = taskService.createTask("Comprar medicamentos");
        
        System.out.println("\n--- Lista de tareas ---");
        for (Task t : repository.findAll()) {
            System.out.println("- " + t.getNombre());
        }
    }
}