package edu.utvt.examenelias;
import edu.utvt.examenelias.data.entities.Evaluacion;
import edu.utvt.examenelias.data.repositories.EvaluacionRepository;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootTest
public class EvaluacionTests {

    Logger LOGGER = LoggerFactory.getLogger(EvaluacionTests.class);

    @Autowired
    private EvaluacionRepository evaluacionRepository;

    @Test
    void addEvaluacion(){

        Evaluacion e = new Evaluacion();

        e.setRespuesta1(5);
        e.setRespuesta2(4);
        e.setRespuesta3(5);
        e.setComentario("Buen docente");

        evaluacionRepository.save(e);

        Assertions.assertNotNull(e.getId());

        LOGGER.info("Evaluacion guardada: " + e);
    }
}