package edu.utvt.examenelias;

import edu.utvt.examenelias.data.entities.Estudiante;
import edu.utvt.examenelias.data.repositories.EstudianteRepository;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootTest
public class EstudianteTests {

    Logger LOGGER = LoggerFactory.getLogger(EstudianteTests.class);

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Test
    void addEstudiante() {

        Estudiante e = new Estudiante(null,"Juan Perez","juan2@correo.com");

        estudianteRepository.save(e);

        Assertions.assertNotNull(e.getId(),"El id del estudiante no debe ser null");
        LOGGER.info("Estudiante guardado: " + e);
    }

    @Test
    void updateEstudiante(){

        Estudiante e = estudianteRepository.findAll().getFirst();

        Assertions.assertNotNull(e);

        e.setNombre("Juan Actualizado");

        estudianteRepository.save(e);

        LOGGER.info("Estudiante actualizado: " + e);
    }

    @Test
    void deleteEstudiante(){

        Estudiante e = estudianteRepository.findAll().getLast();

        estudianteRepository.delete(e);

        e = estudianteRepository.findById(e.getId()).orElse(null);

        Assertions.assertNull(e);

        LOGGER.info("Estudiante eliminado");
    }
}