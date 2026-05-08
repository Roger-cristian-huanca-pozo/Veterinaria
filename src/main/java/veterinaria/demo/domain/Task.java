package veterinaria.demo.domain;

public class Task {
    private String nombre;
    
    public Task(String nombre) {
        this.nombre = nombre;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}