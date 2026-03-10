package edu.utvt.examenelias.data.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import edu.utvt.examenelias.data.entities.Evaluacion;

public interface EvaluacionRepository extends JpaRepository<Evaluacion, Long> {
}
