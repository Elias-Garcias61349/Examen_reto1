package edu.utvt.examenelias.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import edu.utvt.examenelias.data.entities.Cuestionario;
import edu.utvt.examenelias.data.repositories.CuestionarioRepository;

@RestController
@RequestMapping("/cuestionarios")
@RequiredArgsConstructor
public class CuestionarioController {

    private final CuestionarioRepository repository;

    @GetMapping
    public List<Cuestionario> listar(){
        return repository.findAll();
    }

    @PostMapping
    public Cuestionario crear(@RequestBody Cuestionario cuestionario){
        return repository.save(cuestionario);
    }

}
