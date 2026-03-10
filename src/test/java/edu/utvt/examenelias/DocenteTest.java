package edu.utvt.examenelias;


import edu.utvt.examenelias.data.entities.Docente;
import edu.utvt.examenelias.data.repositories.DocenteRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootTest
public class DocenteTest {

    Logger LOGGER = LoggerFactory.getLogger(DocenteTest.class);

    @Autowired
    private DocenteRepository docenteRepository;

    @Test
    void addDocente(){

        Docente d = new Docente(null,"Carlos Lopez","Sistemas");

        docenteRepository.save(d);

        Assertions.assertNotNull(d.getId());

        LOGGER.info("Docente guardado: " + d);
    }

}
