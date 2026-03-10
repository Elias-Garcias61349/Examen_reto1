package edu.utvt.examenelias.data.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import edu.utvt.examenelias.data.entities.Estudiante;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

}