package api.tarea;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class ControllerTareas {
    private final Tarea tarea1 = new Tarea(1, "Desayunar", false);
    private final Tarea tarea2 = new Tarea(2, "Guardar la ropa", false);
    private final Tarea tarea3 = new Tarea(3, "Poner las puertas de los armarios", false);
    @GetMapping("/tareas")
    public List<Tarea> mostrarTareas() {
        
        return List.of(tarea1,tarea2,tarea3);
    }
    
}
