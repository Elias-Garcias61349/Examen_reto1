package edu.utvt.examenelias.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.utvt.examenelias.data.entities.Docente;

public interface DocenteRepository extends JpaRepository<Docente, Long> {
}
