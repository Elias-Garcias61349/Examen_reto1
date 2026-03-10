package edu.utvt.examenelias.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.utvt.examenelias.data.entities.Cuestionario;

public interface CuestionarioRepository extends JpaRepository<Cuestionario, Long> {
}