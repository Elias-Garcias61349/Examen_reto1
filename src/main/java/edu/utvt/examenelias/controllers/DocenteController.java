package edu.utvt.examenelias.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import edu.utvt.examenelias.data.entities.Docente;
import edu.utvt.examenelias.data.repositories.DocenteRepository;

@RestController
@RequestMapping("/docentes")
@RequiredArgsConstructor
public class DocenteController {

    private final DocenteRepository repository;

    @GetMapping
    public List<Docente> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Docente crear(@RequestBody Docente docente) {
        return repository.save(docente);
    }

}
