package edu.utvt.examenelias.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import edu.utvt.examenelias.data.entities.Evaluacion;
import edu.utvt.examenelias.data.services.EvaluacionService;

@RestController
@RequestMapping("/evaluaciones")
@RequiredArgsConstructor
public class EvaluacionController {

    private final EvaluacionService service;

    @PostMapping
    public Evaluacion crear(@RequestBody Evaluacion evaluacion){
        return service.guardar(evaluacion);
    }

    @GetMapping
    public List<Evaluacion> listar(){
        return service.listar();
    }
}
