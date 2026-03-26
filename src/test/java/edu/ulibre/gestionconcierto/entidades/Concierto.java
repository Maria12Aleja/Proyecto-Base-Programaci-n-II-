package edu.ulibre.gestionconcierto.entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table (name ="concierto")
public class Concierto {
    private Long id;
    private String nombre;
    private Integer evento;
}

