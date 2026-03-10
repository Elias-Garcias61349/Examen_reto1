package edu.utvt.examenelias.controllers;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import edu.utvt.examenelias.data.entities.Estudiante;
import edu.utvt.examenelias.data.repositories.EstudianteRepository;

@RestController
@RequestMapping("/estudiantes")
@RequiredArgsConstructor
public class EstudianteController {

    private final EstudianteRepository repository;

    @GetMapping
    public List<Estudiante> listar(){
        return repository.findAll();
    }

    @PostMapping
    public Estudiante crear(@RequestBody Estudiante estudiante){
        return repository.save(estudiante);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        repository.deleteById(id);
    }
}
