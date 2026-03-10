package edu.utvt.examenelias.data.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

import edu.utvt.examenelias.data.entities.Evaluacion;
import edu.utvt.examenelias.data.repositories.EvaluacionRepository;

@Service
@RequiredArgsConstructor
public class EvaluacionService {

    private final EvaluacionRepository repository;

    public Evaluacion guardar(Evaluacion evaluacion){

        double promedio =
                (evaluacion.getRespuesta1()
                        + evaluacion.getRespuesta2()
                        + evaluacion.getRespuesta3()) / 3.0;

        evaluacion.setPuntajeFinal(promedio);

        return repository.save(evaluacion);
    }

    public List<Evaluacion> listar(){
        return repository.findAll();
    }

}