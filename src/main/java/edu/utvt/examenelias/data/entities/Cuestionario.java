package edu.utvt.examenelias.data.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tb_cuestionarios")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cuestionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String pregunta1;

    @Column(nullable = false)
    private String pregunta2;

    @Column(nullable = false)
    private String pregunta3;

}