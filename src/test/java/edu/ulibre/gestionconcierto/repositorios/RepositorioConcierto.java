package edu.ulibre.gestionconcierto.repositorios;

import edu.ulibre.gestionconcierto.entidades.Concierto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioConcierto extends JpaRepository<Concierto, Long> {
}
