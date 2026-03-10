package edu.utvt.examenelias.data.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Evaluacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "estudiante_id")
    private Estudiante evaluador;

    @ManyToOne
    @JoinColumn(name = "docente_id")
    private Docente evaluado;

    @ManyToOne
    @JoinColumn(name = "cuestionario_id")
    private Cuestionario cuestionario;

    private int respuesta1;
    private int respuesta2;
    private int respuesta3;

    @Column(length = 500)
    private String comentario;

    private double puntajeFinal;

}
