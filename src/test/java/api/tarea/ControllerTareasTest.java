package api.tarea;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.hasSize;

@WebMvcTest(ControllerTareas.class)
class ControllerTareasTest {
	@Autowired 
	private MockMvc mockMvc;
	@Test
	void elControladorDeberiaDevolverLasTresTareas() throws Exception {
		mockMvc.perform(get("/tareas")).andExpect(status().isOk()).andExpect(jsonPath("$", hasSize(3)));
	}

}
