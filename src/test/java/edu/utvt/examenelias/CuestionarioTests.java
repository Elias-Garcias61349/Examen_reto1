package edu.utvt.examenelias;

import edu.utvt.examenelias.data.entities.Cuestionario;
import edu.utvt.examenelias.data.repositories.CuestionarioRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootTest
public class CuestionarioTests {

    Logger LOGGER = LoggerFactory.getLogger(CuestionarioTests.class);

    @Autowired
    private CuestionarioRepository cuestionarioRepository;

    @Test
    void addCuestionario(){

        Cuestionario c = new Cuestionario(
                null,
                "¿Explica bien?",
                "¿Resuelve dudas?",
                "¿Llega puntual?"
        );

        cuestionarioRepository.save(c);

        Assertions.assertNotNull(c.getId());

        LOGGER.info("Cuestionario guardado: " + c);
    }
}