package com.proyect.aumno.Alumno.Controller;

import com.proyect.aumno.Alumno.Client.Models.DTO.CursoDTO;
import com.proyect.aumno.Alumno.Exceptions.CursoInvalidoException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proyect.aumno.Alumno.Model.DTO.AlumnoDTO;
import com.proyect.aumno.Alumno.Service.AlumnoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;


@RestController
@RequestMapping("/alumnos")
@Tag(name = "Alumno", description = "Operaciones relacionadas a alumnos")
public class AlumnoController {
    
    @Autowired
    private AlumnoService alumnoService;

    @GetMapping
    @Operation(summary = "Listar Todos los alumnos", description = "Mostrar todos los alumnos")
    public ResponseEntity<List<AlumnoDTO>> getMostrarTodosAlumnos() throws ExecutionException, InterruptedException, TimeoutException {
        List<AlumnoDTO> alumnoDTOS = alumnoService.obtenerTodosLosAlumnos();
        return ResponseEntity.ok(alumnoDTOS);
    }

    @GetMapping("/{dni}")
    @Operation(summary = "Mostrar el alumno por dni", description = "Filtrar alumno por DNI")
    public ResponseEntity<AlumnoDTO> getFiltrarDni(@PathVariable (value = "dni") String dni) throws ExecutionException, InterruptedException, TimeoutException {

        AlumnoDTO alumnoDTO = alumnoService.obtenerAlumnosPorDni(dni);
        return ResponseEntity.ok(alumnoDTO);

    }

    @PostMapping
    @Operation(summary = "Crear un nuevo alumno", description = "Crea un nuevo alumno con los datos proporcionados")
    public ResponseEntity<Void> postCreacionAlumno(@RequestBody AlumnoDTO alumno) {
        alumnoService.crearAlumno(alumno);
        
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{dni}")
    public ResponseEntity<Void> putAlumno(@RequestBody AlumnoDTO alumno ,@PathVariable (value = "dni") String dni) {
        
        alumnoService.modificarAlumno(alumno,dni);
        return ResponseEntity.ok().build();
    }


    @DeleteMapping("/{dni}")
    public ResponseEntity<Void> deleteAlumno(@PathVariable (value = "dni") String dni) {
        alumnoService.eliminarAlumnoEstadoFalse(dni);
        return ResponseEntity.ok().build();
    
    }


    @GetMapping("/cursos")
    public ResponseEntity<List<CursoDTO>> listarCursos() throws ExecutionException, InterruptedException, TimeoutException , CursoInvalidoException {
        List<CursoDTO> list = alumnoService.cursosDto();
        return ResponseEntity.ok(list);
    }

    @PostMapping("/cursos/{dni}")
    public ResponseEntity<Void> creacionAlumnosCursos(@PathVariable String dni, @RequestBody Set<String> nombreCursos) throws ExecutionException, InterruptedException, TimeoutException {
        alumnoService.crearAlumnosCurso(dni, nombreCursos);
        return ResponseEntity.ok().build();
    }
}